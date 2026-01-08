package com.oplus.tbl.exoplayer2.extractor;

import android.net.Uri;
import com.oplus.aiunit.vision.nm7;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public interface ExtractorsFactory {
    public static final ExtractorsFactory EMPTY = new nm7();

    /* access modifiers changed from: private */
    static /* synthetic */ Extractor[] lambda$static$0() {
        return new Extractor[0];
    }

    Extractor[] createExtractors();

    default Extractor[] createExtractors(Uri uri, Map<String, List<String>> map) {
        return createExtractors();
    }
}
