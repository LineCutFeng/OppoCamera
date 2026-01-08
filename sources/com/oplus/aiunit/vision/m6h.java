package com.oplus.aiunit.vision;

/* compiled from: PickedTaskConfigStrategy.kt */
/* loaded from: classes8.dex */
public final class m6h extends xsl {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f7061a = true;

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
                return "TravelAlbumSetLoad";
            case -194770776:
                if (!str.equals("/PersonPet/PersonPetComplexSet")) {
                    return "LoadTask";
                }
                break;
            case 202359635:
                if (!str.equals("/Memories/MemoriesAlbumSet")) {
                    return "LoadTask";
                }
                return "MemoriesAlbumSetLoad";
            case 1300031251:
                if (!str.equals("/Person/PersonAlbumSet")) {
                    return "LoadTask";
                }
                break;
            case 1446299101:
                if (!str.equals("/Label/LabelAlbumSet")) {
                    return "LoadTask";
                }
                return "LabelAlbumSetLoad";
            default:
                return "LoadTask";
        }
        return "PersonPetAlbumSetLoad";
    }

    @Override // com.oplus.aiunit.vision.xsl
    public final boolean f() {
        return this.f7061a;
    }

    public final int g(int i, String str) {
        String str2;
        switch (str.hashCode()) {
            case -507067373:
                if (!str.equals("/Location/LocationAlbumSet")) {
                    return i;
                }
                return i + 1;
            case -194770776:
                str2 = "/PersonPet/PersonPetComplexSet";
                break;
            case 202359635:
                if (!str.equals("/Memories/MemoriesAlbumSet")) {
                    return i;
                }
                return i + 3;
            case 1300031251:
                str2 = "/Person/PersonAlbumSet";
                break;
            case 1446299101:
                if (!str.equals("/Label/LabelAlbumSet")) {
                    return i;
                }
                return i + 2;
            default:
                return i;
        }
        str.equals(str2);
        return i;
    }
}
