import java.io.File;
import java.io.FileNotFoundException;
import java.nio.file.FileSystem;
import java.util.Scanner;
import java.io.File;

/**
 * Handles interactive navigation of the file system
 * This class reads commands from standard input, interprets them,
 * and invokes operations on the current directory node.
 */
public class Navigator {

    private final FileSystemTree fileSystem;
    private FolderNode currentDirectory;
    private boolean shouldExit;

    /**
     * Constructs a navigator for a given file system tree.
     * The starting location is the root directory.
     */
    public Navigator(FileSystemTree fst) {
        this.fileSystem = fst;
        this.currentDirectory = fst.getRoot();
    }

    /**
     * Starts a command loop that repeatedly reads a line of input,
     * interprets it as a command with arguments, and executes it until
     * a request to terminate is received.
     */
    public void run() {
        shouldExit = false;
        Scanner kb = new Scanner(System.in);

        while (!shouldExit && kb.hasNextLine()) {
            // Prompt can be customized to show current path if desired.
            String line = kb.nextLine();
            processUserInputString(line);
        }

        kb.close();
    }
    
    public static void main(String[] args) {
        Navigator navigator = new Navigator(new FileSystemTree());
        navigator.run();
    }

    /**
     * Executes the commands in a txt file, repeatedly reading a single line,
     * interpreting it as a command with arguments, and executing it until the end of the file
     */
    public void run(String fileName) throws FileNotFoundException {
        Scanner reader = new Scanner(new File(fileName));
        while(reader.hasNext()) {
            String line = reader.nextLine();
            processUserInputString(line);
        }
        reader.close();
    }

    /**
     * Changes the current directory based on a single path argument.
     * Behavior should mirror typical Unix shells:
     *   - "."  refers to the current directory (no change).
     *   - ".." moves to the parent directory (if one exists).
     *   - Paths starting with "/" are interpreted from the root directory.
     *   - Other paths are interpreted relative to the current directory.
     */
    private void cd(String[] args) {
        // TODO: implement directory navigation

        if (args.length == 0) {
            System.out.println("Missing Inputs");
            return;
        }

        String [] inputs = args[0].split("/");

        FolderNode current = currentDirectory;

        if (args[0].startsWith("/")) {
            current = fileSystem.getRoot();

        }
        
        for (String input : inputs) {

            if (input.equals("..")) {
                if (current.getParent() != null) {
                    current = current.getParent();
                }

            } else if (!input.equals("") && !input.equals(".")) {
                FileSystemNode child = current.getChildByName(input);

                if (child != null && child.isFolder()) {
                    current = (FolderNode) child;

                } else {
                    System.out.println("Invalid Steps");
                    return;
                }

            }
        }
        currentDirectory = current;

    }

    /**
     * Lists all items contained directly in the current directory.
     * Output formatting can mirror typical file system listings.
     */
    private void ls(String[] args) {
        // TODO: print names of all child nodes of currentDirectory
        for (FileSystemNode child : currentDirectory.getChildren()) {
            System.out.println(child.getName());
        }
    }

    /**
     * Creates a new directory inside the current directory using the provided name.
     */
    private void mkdir(String[] args) {
        // TODO: read folder name from args and delegate to currentDirectory.addFolder(...)

        if (args.length < 1) {
            System.out.println("Missing Inputs");

        } else if (!currentDirectory.addFolder(args[0])) {
            System.out.println("Already Exists");

        }
       
    }

    /**
     * Creates a new file inside the current directory with a given name and size.
     */
    private void touch(String[] args) {
        // TODO: read file name and size from args and delegate to currentDirectory.addFile(...)

        if (args.length < 2) {
            System.out.println("Missing Inputs");

        } else {
            try {
                int size = Integer.parseInt(args[1]);
                if (!currentDirectory.addFile(args[0], size)) {
                    System.out.println("Already Exists");
                }
            } catch (Exception e) {
                // TODO: handle exception
                System.out.println("Invalid Input");
                return;
            }
            
            
        }

    }

    /**
     * Searches the current directory and its descendants for nodes with a given name
     * and prints their paths.
     */
    private void find(String[] args) {
        // TODO: use recursive search starting at currentDirectory
        if (args.length == 0) {
            System.out.println("Missing Inputs");
            return;
        }
        String goal = args[0];
        if (!currentDirectory.containsNameRecursive(goal)) {
            System.out.println("File not found under current directory");
        } 
        path(currentDirectory, goal);
        
    }

    private void path(FolderNode folder, String goal) {
        if (folder.getName().equals(goal)) {
            System.out.println(folder.toString());
        }
        for (FileSystemNode child : folder.getChildren()) {
            if (child.isFolder()) {
                path((FolderNode) child, goal);
            } else if (child.getName().equals(goal)) {
                System.out.println(child.toString());
            }
        }
    }

    /**
     * Prints the absolute path of the current directory, from the root to this node.
     */
    private void pwd(String[] args) {
        // TODO: use currentDirectory.toString() or similar path builder
        System.out.println(currentDirectory.toString());
    }

    /**
     * Displays the contents of the current directory as a tree, optionally
     * respecting flags or depth limits if provided by the arguments.
     */
    private void tree(String[] args) {
        // TODO: implement tree-style printing with indentation and branch characters
        printTree(currentDirectory, "");
        
    }

    private void printTree(FolderNode folder, String space) {

        for (FileSystemNode child : folder.getChildren()) {
            System.out.println(space + child.getName());
            if (child.isFolder()) {
                printTree((FolderNode) child, space + "   ");
            }
            
        }
    }

    /**
     * Prints how many nodes (files and folders) exist in the current directory
     * and all of its subdirectories.
     */
    private void count(String[] args) {
        // TODO: call a counting method on currentDirectory
        System.out.println(currentDirectory.getTotalNodeCount() - 1);
    }

    /**
     * Prints the total size of all files reachable from the current directory.
     */
    private void size(String[] args) {
        // TODO: call a size-calculation method on currentDirectory
        System.out.println(currentDirectory.getSize());
    }

    /**
     * Prints the depth of the current directory, defined as the number of edges
     * from the root directory down to this directory.
     */
    private void depth(String[] args) {
        // TODO: use a depth method on currentDirectory
        System.out.println(currentDirectory.getDepth());
    }

    /**
     * Prints the height of the current directory, defined as the longest downward
     * distance from this directory to any file or subdirectory beneath it.
     * An empty directory has value 0.
     */
    private void height(String[] args) {
        // TODO: use a height method on currentDirectory
        System.out.println(currentDirectory.getHeight());
    }

    /**
     * Signals that the interactive loop should terminate after the current command.
     */
    private void quit(String[] args) {
        shouldExit = true;
    }

    /**
     * Interprets a line of user input by splitting it into a command and arguments,
     * then forwarding control to the appropriate helper method.
     *
     * Example inputs and how they are interpreted:
     *   "ls"
     *       -> command: "ls"
     *          args: []
     *
     *   "mkdir docs"
     *       -> command: "mkdir"
     *          args: ["docs"]
     *
     *   "touch notes.txt 100"
     *       -> command: "touch"
     *          args: ["notes.txt", "100"]
     *
     *   "cd .."
     *       -> command: "cd"
     *          args: [".."]
     */
    public void processUserInputString(String line) {
        if (line == null || line.trim().isEmpty()) {
            return;
        }

        String[] parts = line.trim().split("\\s+");
        String command = parts[0];
        String[] args = new String[parts.length - 1];
        System.arraycopy(parts, 1, args, 0, args.length);

        switch (command) {
            // cd <folder> : changes directory to the given folder
            // If folder is ".", goes into parent folder
            // If folder is "..", goes into root folder
            case "cd":
                cd(args);
                break;
             case "ls":
                ls(args);
                break;
            // mkdir <name> : makes a directory (folder) in the current directory with the
            // given name
            case "mkdir":
                mkdir(args);
                break;
            // touch <name> <size> : makes a file in the current directory with the given
            // name and given size
            case "touch":
                touch(args);
                break;
            // find <name> : prints the path of every file or folder in this one and its
            // subfolders with the given name
            case "find":
                find(args);
                break;
            // pwd : prints the total path of the current directory
            case "pwd":
                pwd(args);
                break;
                // tree -l [level] -d : Prints the contents of the folder
                // and the contents of the folders within etc. as a tree, e.g.:
                /*
                 * ├── file0
                 * ├── folder0
                 * │ ├── folderInsideThat
                 * │ │ └── fileInAboveFolder
                 * │ └── fileInFolder0
                 * └── emptyFolder
                 */
                // Note the spacing and funky characters; VSCode's autoformatting messes
                // with the above spacing, so please see the text document on the Hub for proper
                // formatting
            case "tree":
                tree(args);
                break;
                /* Note that all of the below commands are non-standard */
                // count : prints the total count of all files and folders included in the
                // current directory and its subfolders
            case "count":
                count(args);
                break;
                // size : prints the total size of all files included in the current directory
                // and its subfolders
            case "size":
                size(args);
                break;
                // depth : prints the depth of the current directory, i.e. 0 if it's the root
            case "depth":
                depth(args);
                break;
                // height : prints the height of the current directory, i.e. 0 if it has no
                // files or folders
            case "height":
                height(args);
                break;
                // quit : sets shouldExit to false
            case "quit":
                quit(args);
                break;
            default:
                // Unknown commands can be reported back to the user.
                System.out.println("Unrecognized command: " + command);
        }
    }
}
