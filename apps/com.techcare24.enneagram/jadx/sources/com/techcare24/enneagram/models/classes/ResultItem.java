package com.techcare24.enneagram.models.classes;

/* JADX INFO: loaded from: classes2.dex */
public class ResultItem {
    private String content;
    private ResultItemTag tag;
    private String title;
    private ItemType type;

    public enum ItemType {
        MBTI_TYPES,
        NORMAL
    }

    public ResultItem(String title, String content, ItemType type) {
        this.title = title;
        this.content = content;
        this.type = type;
    }

    public ResultItem(ResultItemTag tag, String title, String content, ItemType type) {
        this.tag = tag;
        this.title = title;
        this.content = content;
        this.type = type;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public ItemType getType() {
        return this.type;
    }

    public void setType(ItemType type) {
        this.type = type;
    }

    public ResultItemTag getTag() {
        return this.tag;
    }

    public void setTag(ResultItemTag tag) {
        this.tag = tag;
    }
}
