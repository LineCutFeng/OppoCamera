package com.oplus.gallery.albumsetpage.travel.utils;

import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ScreenStateHelper.kt */
@SourceDebugExtension({"SMAP\nScreenStateHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenStateHelper.kt\ncom/oplus/gallery/albumsetpage/travel/utils/ScreenStateHelper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,132:1\n29#2:133\n81#3:134\n*S KotlinDebug\n*F\n+ 1 ScreenStateHelper.kt\ncom/oplus/gallery/albumsetpage/travel/utils/ScreenStateHelper\n*L\n47#1:133\n47#1:134\n*E\n"})
/* loaded from: classes8.dex */
public final class ScreenStateHelper {

    /* renamed from: a  reason: collision with root package name */
    public final BaseActivity f13449a;

    /* compiled from: ScreenStateHelper.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/albumsetpage/travel/utils/ScreenStateHelper$ScreenState;", "", "key", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "PORTRAIT", "LANDSCAPE", "FOLD_INNER_PORTRAIT", "FOLD_INNER_LANDSCAPE", "FOLD_OUTER_PORTRAIT", "FOLD_OUTER_LANDSCAPE", "FLOATING_WINDOW", "MULTI_WINDOW", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class ScreenState extends Enum<ScreenState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ScreenState[] $VALUES;
        private final String key;
        public static final ScreenState PORTRAIT = new ScreenState("PORTRAIT", 0, "portrait");
        public static final ScreenState LANDSCAPE = new ScreenState("LANDSCAPE", 1, "landscape");
        public static final ScreenState FOLD_INNER_PORTRAIT = new ScreenState("FOLD_INNER_PORTRAIT", 2, "fold_inner_portrait");
        public static final ScreenState FOLD_INNER_LANDSCAPE = new ScreenState("FOLD_INNER_LANDSCAPE", 3, "fold_inner_landscape");
        public static final ScreenState FOLD_OUTER_PORTRAIT = new ScreenState("FOLD_OUTER_PORTRAIT", 4, "fold_outer_portrait");
        public static final ScreenState FOLD_OUTER_LANDSCAPE = new ScreenState("FOLD_OUTER_LANDSCAPE", 5, "fold_outer_landscape");
        public static final ScreenState FLOATING_WINDOW = new ScreenState("FLOATING_WINDOW", 6, "floating_window");
        public static final ScreenState MULTI_WINDOW = new ScreenState("MULTI_WINDOW", 7, "multi_window");

        private static final /* synthetic */ ScreenState[] $values() {
            return new ScreenState[]{PORTRAIT, LANDSCAPE, FOLD_INNER_PORTRAIT, FOLD_INNER_LANDSCAPE, FOLD_OUTER_PORTRAIT, FOLD_OUTER_LANDSCAPE, FLOATING_WINDOW, MULTI_WINDOW};
        }

        static {
            ScreenState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ScreenState(String str, int i, String str2) {
            this.key = str2;
        }

        public static EnumEntries<ScreenState> getEntries() {
            return $ENTRIES;
        }

        public static ScreenState valueOf(String str) {
            return (ScreenState) Enum.valueOf(ScreenState.class, str);
        }

        public static ScreenState[] values() {
            return (ScreenState[]) $VALUES.clone();
        }

        public final String getKey() {
            return this.key;
        }
    }

    public ScreenStateHelper(BaseActivity baseActivity) {
        this.f13449a = baseActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Throwable] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.albumsetpage.travel.utils.ScreenStateHelper.ScreenState a() {
        /*
        // Method dump skipped, instructions count: 237
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.travel.utils.ScreenStateHelper.a():com.oplus.gallery.albumsetpage.travel.utils.ScreenStateHelper$ScreenState");
    }
}
