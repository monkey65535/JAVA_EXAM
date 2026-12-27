package com.practice.ch09;

import java.util.ArrayList;
import java.util.List;

/**
 * Java-9 数据结构 · 树节点（文档：拥有父子关系的结构，例如文件夹和文件、后台系统中的菜单）。
 * 本类已写好，供 J09DataStructures 里的树遍历题使用。
 */
public class MenuNode {
    private final int id;
    private final String name;
    private final List<MenuNode> children = new ArrayList<MenuNode>();

    public MenuNode(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addChild(MenuNode child) {
        children.add(child);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<MenuNode> getChildren() {
        return children;
    }
}
