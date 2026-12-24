package tesis.three_t.tree_testing.studies.domain.rounds.trees;

import java.util.ArrayList;
import java.util.List;

import tesis.three_t.tree_testing.core.Entity;

public class TreeNode extends Entity<TreeNodeId> {
  private final TreeNodeContent content;
  private final List<TreeNode> children;
  private final TreeNodeId parentId;

  private TreeNode(TreeNodeId id, TreeNodeContent content, TreeNodeId parentId) {
    super(id);
    this.content = content;
    this.parentId = parentId;

    this.children = new ArrayList<>();
  }

  public static TreeNode create(Long id, String content, Long parentId) {
    TreeNodeId parent = parentId != null ? TreeNodeId.from(parentId) : null;
    return new TreeNode(
        TreeNodeId.from(id),
        TreeNodeContent.from(content),
        parent);
  }

  public TreeNodeContent getContent() {
    return content;
  }

  public TreeNodeId getParentId() {
    return parentId;
  }

  public List<TreeNode> getChildren() {
    return children.stream().toList();
  }

  public void addChild(TreeNode child) {
    this.children.add(child);
  }
}
