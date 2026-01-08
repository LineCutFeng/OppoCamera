package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import android.content.Context;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.rdh;
import com.oplus.aiunit.vision.ym4;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.tblplayer.misc.MediaInfo;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCoordinateLayoutInfoManager.kt */
/* loaded from: classes9.dex */
public final class PhotoCoordinateLayoutInfoManager {

    /* renamed from: a  reason: collision with root package name */
    public final rdh f14483a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoCoordinateLayoutInfoManager$ContentType;", "", "(Ljava/lang/String;I)V", "Image", "Video", MediaInfo.RENDERER_TYPE_UNKNOWN, "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class ContentType extends Enum<ContentType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ContentType[] $VALUES;
        public static final ContentType Image = new ContentType("Image", 0);
        public static final ContentType Video = new ContentType("Video", 1);
        public static final ContentType Unknown = new ContentType(MediaInfo.RENDERER_TYPE_UNKNOWN, 2);

        private static final /* synthetic */ ContentType[] $values() {
            return new ContentType[]{Image, Video, Unknown};
        }

        static {
            ContentType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ContentType(String str, int i) {
        }

        public static EnumEntries<ContentType> getEntries() {
            return $ENTRIES;
        }

        public static ContentType valueOf(String str) {
            return (ContentType) Enum.valueOf(ContentType.class, str);
        }

        public static ContentType[] values() {
            return (ContentType[]) $VALUES.clone();
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoCoordinateLayoutInfoManager$Placement;", "", "(Ljava/lang/String;I)V", "isCenter", "", "isEnd", "isStart", "Center", "Start", "End", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class Placement extends Enum<Placement> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Placement[] $VALUES;
        public static final Placement Center = new Placement("Center", 0);
        public static final Placement Start = new Placement("Start", 1);
        public static final Placement End = new Placement("End", 2);

        private static final /* synthetic */ Placement[] $values() {
            return new Placement[]{Center, Start, End};
        }

        static {
            Placement[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Placement(String str, int i) {
        }

        public static EnumEntries<Placement> getEntries() {
            return $ENTRIES;
        }

        public static Placement valueOf(String str) {
            return (Placement) Enum.valueOf(Placement.class, str);
        }

        public static Placement[] values() {
            return (Placement[]) $VALUES.clone();
        }

        public final boolean isCenter() {
            if (this == Center) {
                return true;
            }
            return false;
        }

        public final boolean isEnd() {
            if (this == End) {
                return true;
            }
            return false;
        }

        public final boolean isStart() {
            if (this == Start) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0005R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoCoordinateLayoutInfoManager$PresentationType;", "", "(Ljava/lang/String;I)V", "isDetail", "", "()Z", "isPreview", "isThumbnail", "Thumbnail", "Preview", "Detail", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class PresentationType extends Enum<PresentationType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PresentationType[] $VALUES;
        public static final PresentationType Thumbnail = new PresentationType("Thumbnail", 0);
        public static final PresentationType Preview = new PresentationType("Preview", 1);
        public static final PresentationType Detail = new PresentationType("Detail", 2);

        private static final /* synthetic */ PresentationType[] $values() {
            return new PresentationType[]{Thumbnail, Preview, Detail};
        }

        static {
            PresentationType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private PresentationType(String str, int i) {
        }

        public static EnumEntries<PresentationType> getEntries() {
            return $ENTRIES;
        }

        public static PresentationType valueOf(String str) {
            return (PresentationType) Enum.valueOf(PresentationType.class, str);
        }

        public static PresentationType[] values() {
            return (PresentationType[]) $VALUES.clone();
        }

        public final boolean isDetail() {
            if (this == Detail) {
                return true;
            }
            return false;
        }

        public final boolean isPreview() {
            if (this == Preview) {
                return true;
            }
            return false;
        }

        public final boolean isThumbnail() {
            if (this == Thumbnail) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final PhotoItemViewData f14484a;
        public final PresentationType b;
        public final float c;
        public final ContentType d;
        public final int e;
        public final int f;
        public final Placement g;

        public a(PhotoItemViewData photoItemViewData, PresentationType presentationType, float f, ContentType contentType, int i, int i2, Placement placement) {
            Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
            Intrinsics.checkNotNullParameter(presentationType, "presentationType");
            Intrinsics.checkNotNullParameter(contentType, "type");
            Intrinsics.checkNotNullParameter(placement, "placement");
            this.f14484a = photoItemViewData;
            this.b = presentationType;
            this.c = f;
            this.d = contentType;
            this.e = i;
            this.f = i2;
            this.g = placement;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f14484a, aVar.f14484a) && this.b == aVar.b && Float.compare(this.c, aVar.c) == 0 && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f && this.g == aVar.g) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            int a2 = ym4.a(this.c, (hashCode + (this.f14484a.hashCode() * 31)) * 31, 31);
            return this.g.hashCode() + l65.a(this.f, l65.a(this.e, (this.d.hashCode() + a2) * 31, 31), 31);
        }

        public final String toString() {
            return "PhotoItemCoordinateState(viewData=" + this.f14484a + ", presentationType=" + this.b + ", percent=" + this.c + ", type=" + this.d + ", widthSource=" + this.e + ", heightSource=" + this.f + ", placement=" + this.g + ')';
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14485a;

        static {
            int[] iArr = new int[ContentType.values().length];
            try {
                iArr[ContentType.Image.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ContentType.Video.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14485a = iArr;
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<a> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.$context);
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<d> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final d invoke() {
            return new d(this.$context);
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<e> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final e invoke() {
            return new e(this.$context);
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<t> {
        final /* synthetic */ Context $context;
        final /* synthetic */ PhotoCoordinateLayoutInfoManager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context, PhotoCoordinateLayoutInfoManager photoCoordinateLayoutInfoManager) {
            super(0);
            this.$context = context;
            this.this$0 = photoCoordinateLayoutInfoManager;
        }

        @Override // kotlin.jvm.functions.Function0
        public final t invoke() {
            return new t(this.$context, this.this$0.f14483a);
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<u> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final u invoke() {
            return new u(this.$context);
        }
    }

    public PhotoCoordinateLayoutInfoManager(Context context, rdh rdh) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rdh, "playbackSizeSpecCalculator");
        this.f14483a = rdh;
        this.b = LazyKt.lazy(new d(context));
        this.c = LazyKt.lazy(new f(context, this));
        this.d = LazyKt.lazy(new e(context));
        this.e = LazyKt.lazy(new g(context));
        this.f = LazyKt.lazy(new c(context));
    }

    public static ThumbLineLayoutManager.g a(PhotoCoordinateLayoutInfoManager photoCoordinateLayoutInfoManager, ContentType contentType, PhotoItemViewData photoItemViewData, PresentationType presentationType, boolean z, int i) {
        if ((i & 2) != 0) {
            photoItemViewData = null;
        }
        if ((i & 4) != 0) {
            presentationType = PresentationType.Thumbnail;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        photoCoordinateLayoutInfoManager.getClass();
        Intrinsics.checkNotNullParameter(contentType, "type");
        Intrinsics.checkNotNullParameter(presentationType, "presentationType");
        return photoCoordinateLayoutInfoManager.b(contentType).d(photoItemViewData, presentationType, z);
    }

    public final c b(ContentType contentType) {
        int i = b.f14485a[contentType.ordinal()];
        if (i == 1) {
            return (d) this.b.getValue();
        }
        if (i != 2) {
            return (a) this.f.getValue();
        }
        return (t) this.c.getValue();
    }
}
