package com.oplus.aiunit.vision;

/* compiled from: ExploreTabTaskConfigStrategy.kt */
/* loaded from: classes8.dex */
public final class kf7 extends xsl {
    @Override // com.oplus.aiunit.vision.xsl
    public final ld7 a() {
        return new ld7(true, null, 6);
    }

    @Override // com.oplus.aiunit.vision.xsl
    public final <T> int b(T t) {
        if (!(t instanceof String)) {
            return 100;
        }
        return g(0, (String) t);
    }

    @Override // com.oplus.aiunit.vision.xsl
    public final <T> int c(T t) {
        if (!(t instanceof String)) {
            return 100;
        }
        return g(11, (String) t);
    }

    @Override // com.oplus.aiunit.vision.xsl
    public final <T> String e(T t) {
        if (!(t instanceof String)) {
            return "LoadTask";
        }
        String str = (String) t;
        switch (str.hashCode()) {
            case -507067373:
                if (!str.equals("/Location/LocationAlbumSet")) {
                    return "LoadTask";
                }
                return "LocationAlbumSetLoad";
            case 202359635:
                if (!str.equals("/Memories/MemoriesAlbumSet")) {
                    return "LoadTask";
                }
                return "MemoriesAlbumSetLoad";
            case 1100642256:
                if (!str.equals("/Person/ExplorePersonAlbumSet")) {
                    return "LoadTask";
                }
                return "PersonAlbumSetLoad";
            case 1446299101:
                if (!str.equals("/Label/LabelAlbumSet")) {
                    return "LoadTask";
                }
                return "LabelAlbumSetLoad";
            default:
                return "LoadTask";
        }
    }

    public final int g(int i, String str) {
        switch (str.hashCode()) {
            case -507067373:
                if (!str.equals("/Location/LocationAlbumSet")) {
                    return i;
                }
                return i + 1;
            case 202359635:
                if (!str.equals("/Memories/MemoriesAlbumSet")) {
                    return i;
                }
                return i + 3;
            case 1100642256:
                str.equals("/Person/ExplorePersonAlbumSet");
                return i;
            case 1446299101:
                if (!str.equals("/Label/LabelAlbumSet")) {
                    return i;
                }
                return i + 2;
            default:
                return i;
        }
    }
}
