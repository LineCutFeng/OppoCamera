package com.oplus.gallery.framework.editingability.cache;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.aiunit.vision.a42;
import com.oplus.aiunit.vision.f96;
import com.oplus.aiunit.vision.gg8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.pv7;
import com.oplus.aiunit.vision.qi8;
import com.oplus.decoder.Image;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.io.File;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Content.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\n\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\tH\u0016J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0003H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0003H\u0016J\b\u0010\u001d\u001a\u00020\u0003H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u0003XD¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/oplus/gallery/framework/editingability/cache/BitmapContent;", "Lcom/oplus/gallery/framework/editingability/cache/BaseContent;", "key", "", "supportCache", "", "bitmap", "Landroid/graphics/Bitmap;", "supportLossless", "", "(Ljava/lang/String;ILandroid/graphics/Bitmap;Z)V", "colorSpace", "Landroid/graphics/ColorSpace;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "losslessBitmapConfig", "Landroid/graphics/Bitmap$Config;", TriggerEvent.NOTIFICATION_TAG, "getTag", "()Ljava/lang/String;", "getBitmap", "getContentLock", "getContentSize", "isRecycle", "loadContentFromFile", "filePath", "recycle", "", "saveContentToFile", "toString", "editingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Content.kt\ncom/oplus/gallery/framework/editingability/cache/BitmapContent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,345:1\n1#2:346\n*E\n"})
/* loaded from: classes9.dex */
public final class BitmapContent extends BaseContent {
    private transient Bitmap bitmap;
    private final ColorSpace colorSpace;
    private final ReentrantLock lock;
    private final Bitmap.Config losslessBitmapConfig;
    private final boolean supportLossless;
    private final String tag;

    /* compiled from: Content.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$startTime, new StringBuilder("getContentFromFile, cost time="));
        }
    }

    /* compiled from: Content.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ String $filePath;
        final /* synthetic */ BitmapContent this$0;

        /* compiled from: Content.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ String $filePath;
            final /* synthetic */ long $startTime;
            final /* synthetic */ boolean $success;
            final /* synthetic */ BitmapContent this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, long j, BitmapContent bitmapContent, String str) {
                super(0);
                this.$success = z;
                this.$startTime = j;
                this.this$0 = bitmapContent;
                this.$filePath = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("saveContentToFile, success:");
                sb.append(this.$success);
                sb.append(" cost time=");
                mu7.b(System.currentTimeMillis(), this.$startTime, sb, ", bitmap:");
                sb.append(this.this$0.bitmap);
                sb.append(" supportLossless:");
                sb.append(this.this$0.supportLossless);
                sb.append(" fileLength:");
                sb.append(new File(this.$filePath).length());
                return sb.toString();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, BitmapContent bitmapContent) {
            super(0);
            this.$filePath = str;
            this.this$0 = bitmapContent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            long currentTimeMillis = System.currentTimeMillis();
            pv7.i(this.$filePath);
            if (!this.this$0.supportLossless) {
                z = Image.saveBitmapAsBmp(this.this$0.bitmap, this.$filePath);
            } else {
                z = Image.saveBitmapAsStream(this.this$0.bitmap, this.$filePath);
            }
            Boolean valueOf = Boolean.valueOf(z);
            BitmapContent bitmapContent = this.this$0;
            String str = this.$filePath;
            f96.a(kg8.f6299a, bitmapContent.getTag(), new a(valueOf.booleanValue(), currentTimeMillis, bitmapContent, str));
            return valueOf;
        }
    }

    public /* synthetic */ BitmapContent(String str, int i, Bitmap bitmap, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, bitmap, (i2 & 8) != 0 ? true : z);
    }

    @Override // com.oplus.gallery.framework.editingability.cache.BaseContent, com.oplus.gallery.framework.editingability.cache.IContent
    public Bitmap getBitmap() {
        return this.bitmap;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.BaseContent, com.oplus.gallery.framework.editingability.cache.ICacheable, com.oplus.gallery.framework.editingability.cache.IContent
    public ReentrantLock getContentLock() {
        return this.lock;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.ICacheable, com.oplus.gallery.framework.editingability.cache.IContent
    public int getContentSize() {
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            return bitmap.getByteCount();
        }
        return 0;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.BaseContent
    public String getTag() {
        return this.tag;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.ICacheable
    public boolean isRecycle() {
        Bitmap bitmap = this.bitmap;
        if (bitmap == null || !bitmap.isRecycled()) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0018, code lost:
        if (r2 == null) goto L_0x001a;
     */
    @Override // com.oplus.gallery.framework.editingability.cache.BaseContent, com.oplus.gallery.framework.editingability.cache.ICacheable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean loadContentFromFile(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "filePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            long r0 = java.lang.System.currentTimeMillis()
            android.graphics.Bitmap r2 = r7.bitmap
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x001a
            boolean r5 = r2.isRecycled()
            r5 = r5 ^ r4
            if (r5 == 0) goto L_0x0017
            goto L_0x0018
        L_0x0017:
            r2 = r3
        L_0x0018:
            if (r2 != 0) goto L_0x004f
        L_0x001a:
            boolean r2 = r7.supportLossless
            if (r2 != 0) goto L_0x0025
            android.graphics.Bitmap r8 = android.graphics.BitmapFactory.decodeFile(r8)
            r7.bitmap = r8
            goto L_0x0044
        L_0x0025:
            int r2 = r7.getWidth()
            int r5 = r7.getHeight()
            android.graphics.Bitmap$Config r6 = r7.losslessBitmapConfig
            android.graphics.Bitmap r2 = android.graphics.Bitmap.createBitmap(r2, r5, r6)
            r7.bitmap = r2
            boolean r8 = com.oplus.decoder.Image.readBitmapFromStream(r2, r8)
            if (r8 != 0) goto L_0x0044
            android.graphics.Bitmap r8 = r7.bitmap
            if (r8 == 0) goto L_0x0042
            r8.recycle()
        L_0x0042:
            r7.bitmap = r3
        L_0x0044:
            android.graphics.ColorSpace r8 = r7.colorSpace
            if (r8 == 0) goto L_0x004f
            android.graphics.Bitmap r2 = r7.bitmap
            if (r2 == 0) goto L_0x004f
            r2.setColorSpace(r8)
        L_0x004f:
            com.oplus.aiunit.vision.kg8 r8 = com.oplus.aiunit.vision.kg8.f6299a
            java.lang.String r2 = r7.getTag()
            com.oplus.gallery.framework.editingability.cache.BitmapContent$a r3 = new com.oplus.gallery.framework.editingability.cache.BitmapContent$a
            r3.<init>(r0)
            com.oplus.aiunit.vision.f96.a(r8, r2, r3)
            android.graphics.Bitmap r7 = r7.bitmap
            if (r7 == 0) goto L_0x0069
            boolean r7 = r7.isRecycled()
            r7 = r7 ^ r4
            if (r7 != r4) goto L_0x0069
            goto L_0x006a
        L_0x0069:
            r4 = 0
        L_0x006a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.editingability.cache.BitmapContent.loadContentFromFile(java.lang.String):boolean");
    }

    @Override // com.oplus.gallery.framework.editingability.cache.ICacheable
    public void recycle() {
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.bitmap = null;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.BaseContent, com.oplus.gallery.framework.editingability.cache.ICacheable
    public boolean saveContentToFile(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        return ((Boolean) qi8.b("saveContentToFile", new b(str, this))).booleanValue();
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("BitmapContent(hashCode=");
        sb.append(hashCode());
        sb.append(", key=");
        sb.append(getKey());
        sb.append(", supportCache=");
        sb.append(getSupportCache());
        sb.append(", supportLossless=");
        sb.append(this.supportLossless);
        sb.append(", losslessBitmapConfig=");
        sb.append(this.losslessBitmapConfig);
        sb.append(", bitmap=");
        return lg2.b(sb, this.bitmap, ')');
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BitmapContent(String str, int i, Bitmap bitmap, boolean z) {
        super(str, i, bitmap.getWidth(), bitmap.getHeight(), bitmap.getByteCount());
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.supportLossless = z;
        this.tag = "Cache#BitmapContent";
        this.bitmap = bitmap;
        this.losslessBitmapConfig = a42.f(bitmap);
        this.colorSpace = bitmap.getColorSpace();
        this.lock = new ReentrantLock();
    }
}
