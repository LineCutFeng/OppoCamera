package cherry;

import kotlin.enums.EnumEntriesKt;

/* compiled from: RequestScope.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
/* loaded from: classes.dex */
public final class watermelon extends Enum<watermelon> {

    /* renamed from: carambola  reason: collision with root package name */
    public static final /* synthetic */ watermelon[] f385carambola;

    static {
        watermelon[] watermelonArr = {new watermelon("SHARE", 0, "Share"), new watermelon("SUPER_SHARE", 1, "SuperShare")};
        f385carambola = watermelonArr;
        EnumEntriesKt.enumEntries(watermelonArr);
    }

    public watermelon(String str, int i, String str2) {
    }

    public static watermelon valueOf(String str) {
        return (watermelon) Enum.valueOf(watermelon.class, str);
    }

    public static watermelon[] values() {
        return (watermelon[]) f385carambola.clone();
    }
}
