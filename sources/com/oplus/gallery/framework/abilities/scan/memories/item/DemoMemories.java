package com.oplus.gallery.framework.abilities.scan.memories.item;

import android.content.Context;
import com.oplus.gallery.framework.abilities.scan.memories.Memories;

/* loaded from: classes9.dex */
public class DemoMemories extends Memories {
    private static final String TAG = "DemoMemories";

    public DemoMemories(Context context) {
        super(context);
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean createMemories() {
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getMemoriesId() {
        return 0;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getNameType() {
        return 0;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean prepareMemories() {
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean scanMemories() {
        return false;
    }
}
