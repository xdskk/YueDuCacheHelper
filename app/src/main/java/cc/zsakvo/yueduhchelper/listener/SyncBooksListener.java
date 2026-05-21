package cc.zsakvo.yueduhchelper.listener;

import java.util.LinkedHashMap;

import cc.zsakvo.yueduhchelper.model.BookInfo;

public interface SyncBooksListener {
    void showBooks(LinkedHashMap<String, BookInfo> books,int type);
}
