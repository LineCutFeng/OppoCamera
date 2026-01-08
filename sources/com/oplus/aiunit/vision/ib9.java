package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.camera.groupphoto.aigcface.AIGCFaceGalleryJavaAPI;
import com.oplus.gallery.framework.abilities.groupphoto.engine.GroupPhotoStatus;
import java.io.FileOutputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoEngine.kt */
/* loaded from: classes9.dex */
public final class ib9 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Bitmap $inputBitmap;
    final /* synthetic */ byte[] $inputFaceData;
    final /* synthetic */ g5i $processCallback;
    final /* synthetic */ hb9 this$0;

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $processTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$processTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<processGroupPhoto> COMPLETE, cost time=");
            long j = this.$processTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<processGroupPhoto> algo state is null， callback FAILED";
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<processGroupPhoto> error it=" + this.$it + "， callback FAILED";
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5417a;

        static {
            int[] iArr = new int[AIGCFaceGalleryJavaAPI.State.values().length];
            try {
                iArr[AIGCFaceGalleryJavaAPI.State.IDEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AIGCFaceGalleryJavaAPI.State.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AIGCFaceGalleryJavaAPI.State.CANCELED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AIGCFaceGalleryJavaAPI.State.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AIGCFaceGalleryJavaAPI.State.COMPLETE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f5417a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ib9(Bitmap bitmap, g5i g5i, byte[] bArr, hb9 hb9) {
        super(0);
        this.$inputBitmap = bitmap;
        this.$processCallback = g5i;
        this.$inputFaceData = bArr;
        this.this$0 = hb9;
    }

    private static final void invoke$lambda$3$lambda$2(hb9 hb9, g5i g5i, byte[] bArr, long j, AIGCFaceGalleryJavaAPI.State state) {
        Unit unit;
        Intrinsics.checkNotNullParameter(hb9, "$this_runCatching");
        Intrinsics.checkNotNullParameter(g5i, "$processCallback");
        Intrinsics.checkNotNullParameter(bArr, "$cacheData");
        if (state != null) {
            int i = d.f5417a[state.ordinal()];
            if (i == 1) {
                ((p99) g5i).a(GroupPhotoStatus.STARTED, null);
            } else if (i == 2) {
                ((p99) g5i).a(GroupPhotoStatus.PROCESSING, null);
            } else if (i == 3) {
                kg8.G(3, "GroupPhotoEngine", "<processGroupPhoto> CANCELED");
                String str = hb9.b;
                ((p99) g5i).a(GroupPhotoStatus.CANCELED, hb9.a().c(bArr));
            } else if (i == 4) {
                kg8.G(3, "GroupPhotoEngine", "<processGroupPhoto> FAILED");
                ((p99) g5i).a(GroupPhotoStatus.FAILED, null);
            } else if (i == 5) {
                String str2 = hb9.b;
                byte[] c2 = hb9.a().c(bArr);
                Intrinsics.checkNotNull(c2);
                String str3 = hb9.c;
                if (bi8.A() == 1) {
                    FileOutputStream fileOutputStream = new FileOutputStream(str3);
                    fileOutputStream.write(c2);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                }
                ((p99) g5i).a(GroupPhotoStatus.COMPLETED, c2);
                kg8.c("GroupPhotoEngine", 5, new a(j));
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.s("GroupPhotoEngine", 3, null, b.INSTANCE, 4);
            ((p99) g5i).a(GroupPhotoStatus.FAILED, null);
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Object obj;
        long currentTimeMillis = System.currentTimeMillis();
        if (this.$inputBitmap.isRecycled()) {
            kg8.l("GroupPhotoEngine", 3, "<processGroupPhoto> inputBitmap is recycle, please check input params!", null);
            ((p99) this.$processCallback).a(GroupPhotoStatus.FAILED, null);
            return;
        }
        byte[] bArr = this.$inputFaceData;
        if (bArr.length == 0) {
            kg8.l("GroupPhotoEngine", 3, "<processGroupPhoto> inputFaceParams is empty, please check input params!", null);
            ((p99) this.$processCallback).a(GroupPhotoStatus.FAILED, null);
            qi8.g();
            return;
        }
        byte[] bArr2 = new byte[0];
        hb9 hb9 = this.this$0;
        String str = hb9.b;
        hb9.getClass();
        if (bi8.A() == 1) {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            fileOutputStream.write(bArr);
            fileOutputStream.flush();
            fileOutputStream.close();
        }
        hb9 hb92 = this.this$0;
        Bitmap bitmap = this.$inputBitmap;
        byte[] bArr3 = this.$inputFaceData;
        g5i g5i = this.$processCallback;
        try {
            Result.Companion companion = Result.Companion;
            AIGCFaceGalleryJavaAPI a2 = hb92.a();
            a2.getClass();
            invoke$lambda$3$lambda$2(hb92, g5i, bArr2, currentTimeMillis, AIGCFaceGalleryJavaAPI.State.RUNNING);
            int processAsync = a2.f13231a.processAsync(bitmap, bArr3, bArr2, 0);
            if (processAsync == -2) {
                invoke$lambda$3$lambda$2(hb92, g5i, bArr2, currentTimeMillis, AIGCFaceGalleryJavaAPI.State.CANCELED);
            } else if (processAsync == 0) {
                invoke$lambda$3$lambda$2(hb92, g5i, bArr2, currentTimeMillis, AIGCFaceGalleryJavaAPI.State.COMPLETE);
            } else {
                invoke$lambda$3$lambda$2(hb92, g5i, bArr2, currentTimeMillis, AIGCFaceGalleryJavaAPI.State.FAILED);
            }
            obj = Result.m99constructorimpl(Integer.valueOf(processAsync));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        g5i g5i2 = this.$processCallback;
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.s("GroupPhotoEngine", 3, null, new c(r0), 4);
            ((p99) g5i2).a(GroupPhotoStatus.FAILED, null);
        }
    }
}
