package com.larchfield.policy.tools;

import java.nio.file.*;

public class QuoteDropWatcher {
    public void watch(Path dir) throws Exception {
        WatchService ws = FileSystems.getDefault().newWatchService();
        dir.register(ws, StandardWatchEventKinds.ENTRY_CREATE);
        while (true) {
            WatchKey key = ws.take();
            key.pollEvents();
            key.reset();
        }
    }
}
