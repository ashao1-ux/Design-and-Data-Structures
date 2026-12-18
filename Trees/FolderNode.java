import java.util.ArrayList;
import java.util.List;

/**
 * Represents a directory in the file system tree.
 * A directory can contain other directories and files as children.
 */
// rm - r name of the folder to delete folder and everything inside it (rm - rf) just delete without asking if sure
//rm - rf / (Delete everything on my computer without asking me if im sure)
public class FolderNode extends FileSystemNode {

    private List<FileSystemNode> children;

    public FolderNode(String name, FolderNode parent) {
        super(name, parent);
        this.children = new ArrayList<>();
    }


    @Override
    public boolean isFolder() {
        return true;
    }

    /**
     * Returns a list view of the children contained directly inside this directory.
     * Modifying the returned list is not required to be supported.
     */
    public List<FileSystemNode> getChildren() {
        // TODO: return the list of child nodes (possibly a defensive copy)
        return children;
    }

    /**
     * Searches the children of this directory for a node whose name matches the input.
     * Only direct children are considered, not deeper descendants.
     */
    public FileSystemNode getChildByName(String childName) {
        // TODO: scan children for a matching name and return the node if found
        for (FileSystemNode fileSystemNode : children) {
            if ((fileSystemNode == null && childName == null) || (fileSystemNode != null && childName != null && fileSystemNode.getName().equals(childName))) {
                return fileSystemNode;
            }
        }
        return null;
    }

    /**
     * Creates a new file directly inside this directory with the given name and size.
     * If a child with the same name already exists, no file is created and false is returned.
     * Otherwise the new file is added and true is returned.
     */
    public boolean addFile(String fileName, int size) {
        // TODO: implement uniqueness check and insertion of a new FileNode
        if (getChildByName(fileName) != null) {
            return false;
        }
        FileNode child = new FileNode(this, fileName, size);
        children.add(child);
        return true;
    }

    /**
     * Creates a new subdirectory directly inside this directory with the given name.
     * If a child with the same name already exists, no folder is created and false is returned.
     * Otherwise the new folder is added and true is returned.
     */
    public boolean addFolder(String folderName) {
        // TODO: implement uniqueness check and insertion of a new FolderNode
         if (getChildByName(folderName) != null) {
            return false;
        }
        FolderNode child =  new FolderNode(folderName, this);
        children.add(child);
        return true;
    }

    /**
     * Searches this directory and all of its descendants for nodes whose name matches the input.
     * When a match is found, its full path can be printed by the caller using toString().
     */
    public boolean containsNameRecursive(String searchName) {
        // TODO: check this directory and all descendants for the given name
        if (this.getName().equals(searchName)) {
            return true;
        }

        for (FileSystemNode child : children) {
            if (child.containsNameRecursive(searchName)) {
                return true;
            }
        }
       
        return false;
    }

    @Override
    public int getHeight() {
        // TODO: compute the maximum height among children; empty folders have value 0
        int maxHeight = 0;
        for (FileSystemNode child : children) {
            if (child.getHeight() + 1 > maxHeight) {
                maxHeight = child.getHeight() + 1;
            }
        }
        return maxHeight;
       
    }

    @Override
    public int getSize() {
        // TODO: sum the sizes of all files contained in this directory and its descendants
        int totalSize = 0;
        for (FileSystemNode child : children) {
            totalSize += child.getSize();
        }
        return totalSize;
    }

    @Override
    public int getTotalNodeCount() {
        // TODO: count this directory plus all descendant files and folders
        int count = 1;
        for (FileSystemNode child : children) {
            count += child.getTotalNodeCount();
        }
        return count;
    }
}
