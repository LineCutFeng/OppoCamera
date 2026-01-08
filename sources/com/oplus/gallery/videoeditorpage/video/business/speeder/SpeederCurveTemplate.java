package com.oplus.gallery.videoeditorpage.video.business.speeder;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SpeederCurveTemplate.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0010\b\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/speeder/SpeederCurveTemplate;", "", "", "value", "I", "getValue", "()I", "<init>", "(Ljava/lang/String;II)V", "Companion", com.baidu.mapauto.auth.net.a.b, "NONE", "MONTAGE", "HEROIC_MOMENT", "BULLET_TIME", "JUMP", "FLASH_IN", "FLASH_OUT", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class SpeederCurveTemplate extends Enum<SpeederCurveTemplate> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SpeederCurveTemplate[] $VALUES;
    private final int value;
    public static final SpeederCurveTemplate NONE = new SpeederCurveTemplate("NONE", 0, 1);
    public static final SpeederCurveTemplate MONTAGE = new SpeederCurveTemplate("MONTAGE", 1, 2);
    public static final SpeederCurveTemplate HEROIC_MOMENT = new SpeederCurveTemplate("HEROIC_MOMENT", 2, 3);
    public static final SpeederCurveTemplate BULLET_TIME = new SpeederCurveTemplate("BULLET_TIME", 3, 4);
    public static final SpeederCurveTemplate JUMP = new SpeederCurveTemplate("JUMP", 4, 5);
    public static final SpeederCurveTemplate FLASH_IN = new SpeederCurveTemplate("FLASH_IN", 5, 6);
    public static final SpeederCurveTemplate FLASH_OUT = new SpeederCurveTemplate("FLASH_OUT", 6, 7);
    public static final a Companion = new a();

    /* compiled from: SpeederCurveTemplate.kt */
    @SourceDebugExtension({"SMAP\nSpeederCurveTemplate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpeederCurveTemplate.kt\ncom/oplus/gallery/videoeditorpage/video/business/speeder/SpeederCurveTemplate$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,71:1\n288#2,2:72\n*S KotlinDebug\n*F\n+ 1 SpeederCurveTemplate.kt\ncom/oplus/gallery/videoeditorpage/video/business/speeder/SpeederCurveTemplate$Companion\n*L\n68#1:72,2\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class a {
    }

    private static final /* synthetic */ SpeederCurveTemplate[] $values() {
        return new SpeederCurveTemplate[]{NONE, MONTAGE, HEROIC_MOMENT, BULLET_TIME, JUMP, FLASH_IN, FLASH_OUT};
    }

    static {
        SpeederCurveTemplate[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SpeederCurveTemplate(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<SpeederCurveTemplate> getEntries() {
        return $ENTRIES;
    }

    public static SpeederCurveTemplate valueOf(String str) {
        return (SpeederCurveTemplate) Enum.valueOf(SpeederCurveTemplate.class, str);
    }

    public static SpeederCurveTemplate[] values() {
        return (SpeederCurveTemplate[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
