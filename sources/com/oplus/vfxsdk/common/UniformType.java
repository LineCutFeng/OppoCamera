package com.oplus.vfxsdk.common;

import com.google.common.net.HttpHeaders;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: COEParse.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/vfxsdk/common/UniformType;", "", "(Ljava/lang/String;I)V", "Vec2", "Vec3", "Vec4", "Color", "Int", HttpHeaders.RANGE, "Float", "UseFBO", "FBO", "Texture", "fv", "Event", "coecommon.1.2.2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class UniformType extends Enum<UniformType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UniformType[] $VALUES;
    public static final UniformType Vec2 = new UniformType("Vec2", 0);
    public static final UniformType Vec3 = new UniformType("Vec3", 1);
    public static final UniformType Vec4 = new UniformType("Vec4", 2);
    public static final UniformType Color = new UniformType("Color", 3);
    public static final UniformType Int = new UniformType("Int", 4);
    public static final UniformType Range = new UniformType(HttpHeaders.RANGE, 5);
    public static final UniformType Float = new UniformType("Float", 6);
    public static final UniformType UseFBO = new UniformType("UseFBO", 7);
    public static final UniformType FBO = new UniformType("FBO", 8);
    public static final UniformType Texture = new UniformType("Texture", 9);
    public static final UniformType fv = new UniformType("fv", 10);
    public static final UniformType Event = new UniformType("Event", 11);

    private static final /* synthetic */ UniformType[] $values() {
        return new UniformType[]{Vec2, Vec3, Vec4, Color, Int, Range, Float, UseFBO, FBO, Texture, fv, Event};
    }

    static {
        UniformType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private UniformType(String str, int i) {
    }

    public static EnumEntries<UniformType> getEntries() {
        return $ENTRIES;
    }

    public static UniformType valueOf(String str) {
        return (UniformType) Enum.valueOf(UniformType.class, str);
    }

    public static UniformType[] values() {
        return (UniformType[]) $VALUES.clone();
    }
}
