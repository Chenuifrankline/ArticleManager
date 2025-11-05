package de.ostfalia.algodat.ws24;

class TreeNode  {
    Article article;
    TreeNode left;
    TreeNode right;

    TreeNode(Article value) {
        this.article = value;
        right = null;
        left = null;
    }
}