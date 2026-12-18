public class Tester {
    FileSystemTree a = new FileSystemTree();
    FolderNode root = a.getRoot();
    FolderNode folderOne = new FolderNode("one", root);
    FileNode file = new FileNode(folderOne, "two", 1);
    
}
