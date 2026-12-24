package tesis.three_t.tree_testing.studies.domain.rounds.trees;

import tesis.three_t.tree_testing.core.Entity;

public class Tree extends Entity<TreeId> {
  private final TreeNode root;

  private Tree(TreeId id, TreeNode root) {
    super(id);
    this.root = root;
  }

  public static Tree create(Long rootId, String rootContent) {
    TreeNode rootNode = TreeNode.create(rootId, rootContent, null);
    return new Tree(TreeId.generate(), rootNode);
  }

  public TreeNode getRoot() {
    return root;
  }
}
