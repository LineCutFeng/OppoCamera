package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainerExtKt;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.framework.abilities.groupphoto.GPVersion;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearConfig;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GroupPhotoFileOperator.kt */
@SourceDebugExtension({"SMAP\nGroupPhotoFileOperator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoFileOperator.kt\ncom/oplus/gallery/framework/abilities/groupphoto/GroupPhotoFileOperator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,810:1\n1#2:811\n1855#3,2:812\n*S KotlinDebug\n*F\n+ 1 GroupPhotoFileOperator.kt\ncom/oplus/gallery/framework/abilities/groupphoto/GroupPhotoFileOperator\n*L\n549#1:812,2\n*E\n"})
/* loaded from: classes9.dex */
public final class tb9 implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public FileExtendedContainer f10276a;

    /* compiled from: GroupPhotoFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close]";
        }
    }

    /* compiled from: GroupPhotoFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $stateCode;
        final /* synthetic */ int $version;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, int i2) {
            super(0);
            this.$stateCode = i;
            this.$version = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getCompatOriginalStateCode] stateCode= " + this.$stateCode + ", version=" + this.$version;
        }
    }

    /* compiled from: GroupPhotoFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ float $version;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f) {
            super(0);
            this.$version = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getGPFileVersion] done. version=" + this.$version;
        }
    }

    /* compiled from: GroupPhotoFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $extraFrameCnt;
        final /* synthetic */ long $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, long j) {
            super(0);
            this.$extraFrameCnt = i;
            this.$start = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getGroupPhotoExtraFrameCnt] parseResult: extraFrameCnt= ");
            sb.append(this.$extraFrameCnt);
            sb.append(". cost=");
            long j = this.$start;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, " ms.");
        }
    }

    /* compiled from: GroupPhotoFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.BooleanRef $isOpenSuccess;
        final /* synthetic */ FileExtendedContainer $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(FileExtendedContainer fileExtendedContainer, Ref.BooleanRef booleanRef) {
            super(0);
            this.$this_apply = fileExtendedContainer;
            this.$isOpenSuccess = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[open] extender.tag = " + this.$this_apply.getTag() + ", isOpenSuccess=" + this.$isOpenSuccess.element;
        }
    }

    /* compiled from: GroupPhotoFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.BooleanRef $isOpenSuccess;
        final /* synthetic */ FileExtendedContainer $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(FileExtendedContainer fileExtendedContainer, Ref.BooleanRef booleanRef) {
            super(0);
            this.$this_apply = fileExtendedContainer;
            this.$isOpenSuccess = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[open] extender.tag = " + this.$this_apply.getTag() + ", isOpenSuccess=" + this.$isOpenSuccess.element;
        }
    }

    /* compiled from: GroupPhotoFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ int $version;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i) {
            super(0);
            this.$version = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[parseCompatSubImageData] cant recognize version ["), this.$version, "], procession will be same as 1.5");
        }
    }

    /* compiled from: GroupPhotoFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[parseCompatSubImageData] error occurred! reason is " + this.$it;
        }
    }

    /* compiled from: GroupPhotoFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[parseCompatSubImageData], EXTENSION_KEY_GROUP_PHOTO_SECONDARY_IMG_COMPAT does not exist, return null";
        }
    }

    /* compiled from: GroupPhotoFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ fb9 $deviceInfo;
        final /* synthetic */ long $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(fb9 fb9, long j) {
            super(0);
            this.$deviceInfo = fb9;
            this.$start = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<parseDeviceInfo> deviceInfo=");
            sb.append(this.$deviceInfo);
            sb.append(" costTime=");
            long j = this.$start;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: GroupPhotoFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ nc9 $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(nc9 nc9) {
            super(0);
            this.$it = nc9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[parseOptimizedState] done. optState=" + this.$it + FilenameUtils.EXTENSION_SEPARATOR;
        }
    }

    /* compiled from: GroupPhotoFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<removeExtraFrames> remove failed!, return false!";
        }
    }

    /* compiled from: GroupPhotoFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ Boolean $removeResult;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(Boolean bool) {
            super(0);
            this.$removeResult = bool;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<removeExtraFrames> has removed!, return " + this.$removeResult + '!';
        }
    }

    /* compiled from: GroupPhotoFileOperator.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(boolean z) {
            super(0);
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[writeFaceUltraList] success=" + this.$it;
        }
    }

    public static wu7 Q(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "groupPhotoInfoData");
        xu7 xu7 = new xu7();
        xu7.setByteBuffer(ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN), 0);
        wu7 wu7 = new wu7();
        xu7.f12273a.c();
        xu7.b.c();
        xu7.c.c();
        wu7.f11861a = xu7.d.c();
        yn7.c(xu7.e, 30);
        yn7.c(xu7.f, 30);
        yn7.c(xu7.g, 30);
        xu7.h.c();
        fj[] fjVarArr = xu7.i;
        Intrinsics.checkNotNullParameter(fjVarArr, "array");
        ArrayList arrayList = new ArrayList();
        for (fj fjVar : fjVarArr) {
            arrayList.add(new nzk(yn7.c(fjVar.f4159a, CameraRearConfig.MAX_APS_SNAP_FACE_POINT_NUM), yn7.c(fjVar.b, CameraRearConfig.MAX_APS_SNAP_FACE_POINT_NUM), yn7.a(fjVar.c, CameraRearConfig.MAX_APS_SNAP_FACE_POINT_NUM)));
        }
        int i2 = wu7.f11861a;
        ej[] ejVarArr = xu7.j;
        Intrinsics.checkNotNullParameter(ejVarArr, "array");
        ArrayList<Rect> arrayList2 = new ArrayList<>();
        for (int i3 = 0; i3 < i2; i3++) {
            ej ejVar = ejVarArr[i3];
            ejVar.getClass();
            arrayList2.add(new Rect(ejVar.f3704a.c(), ejVar.b.c(), ejVar.c.c(), ejVar.d.c()));
        }
        wu7.b = arrayList2;
        yn7.b(xu7.k);
        yn7.b(xu7.l);
        yn7.b(xu7.m);
        yn7.a(xu7.n, 30);
        yn7.a(xu7.o, 30);
        xu7.p.c();
        xu7.q.c();
        xu7.r.c();
        xu7.s.c();
        xu7.t.c();
        xu7.u.c();
        xu7.v.c();
        xu7.w.c();
        return wu7;
    }

    public static ArrayList U0(byte[] bArr) {
        ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        int i2 = order.getInt();
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = order.getInt();
            Rect rect = new Rect(order.getInt(), order.getInt(), order.getInt(), order.getInt());
            byte[] bArr2 = new byte[i4];
            order.get(bArr2);
            arrayList.add(new in7(bArr2, rect));
        }
        return arrayList;
    }

    public final ArrayList G0() {
        Intrinsics.checkNotNullParameter("group.photo.genfacelist", "faceDataType");
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            FileExtendedContainer fileExtendedContainer = this.f10276a;
            if (fileExtendedContainer == null) {
                kg8.G(3, "GroupPhotoFileOperator", "[parseFaceListData], fileExtendedContainer is null, return 0 ");
                return null;
            }
            byte[] extensionData = fileExtendedContainer.getExtensionData("group.photo.genfacelist");
            if (extensionData == null) {
                kg8.G(3, "GroupPhotoFileOperator", "[parseFaceListData], extensionData does not exist, return 0 ");
                return null;
            }
            ArrayList U0 = U0(extensionData);
            kg8.c("GroupPhotoFileOperator", 5, new ac9(U0, currentTimeMillis));
            return U0;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m102exceptionOrNullimpl(Result.m99constructorimpl(ResultKt.createFailure(th)));
            return null;
        }
    }

    public final boolean L1(String str, byte[] bArr) {
        Intrinsics.checkNotNullParameter(str, "ultraFaceDataType");
        Intrinsics.checkNotNullParameter(bArr, "faceData");
        FileExtendedContainer fileExtendedContainer = this.f10276a;
        if (fileExtendedContainer == null) {
            kg8.G(3, "GroupPhotoFileOperator", "[writeFaceUltraList], fileExtendedContainer is null.");
            return false;
        }
        FileExtendedContainer.Editor editor = fileExtendedContainer.editor();
        if (editor == null) {
            kg8.G(3, "GroupPhotoFileOperator", "[writeFaceUltraList], editor is null.");
            return false;
        }
        boolean addExtensionData$default = FileExtendedContainer.Editor.addExtensionData$default(editor, str, bArr, 0, 4, null);
        kg8.c("GroupPhotoFileOperator", 3, new n(addExtensionData$default));
        return addExtensionData$default;
    }

    public final byte[] X() {
        FileExtendedContainer fileExtendedContainer = this.f10276a;
        if (fileExtendedContainer == null) {
            kg8.G(3, "GroupPhotoFileOperator", "[parseCompatSubImageData], fileExtendedContainer is null, return null ");
            return null;
        }
        byte[] extensionData = fileExtendedContainer.getExtensionData("group.photo.secondaryimg.compat");
        if (extensionData == null) {
            kg8.H("GroupPhotoFileOperator", 3, i.INSTANCE);
            return null;
        }
        ByteBuffer order = ByteBuffer.wrap(extensionData).order(ByteOrder.LITTLE_ENDIAN);
        try {
            Result.Companion companion = Result.Companion;
            int i2 = order.getInt();
            if (i2 == 2) {
                int i3 = order.getInt();
                byte[] bArr = new byte[i3];
                order.get(bArr, 0, i3);
                return bArr;
            }
            kg8.H("GroupPhotoFileOperator", 3, new g(i2));
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.s("GroupPhotoFileOperator", 3, null, new h(c2), 4);
            }
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x007a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.nc9 Y0() {
        /*
            r8 = this;
            java.lang.String r0 = "GroupPhotoFileOperator"
            r1 = -1
            r2 = 5
            r3 = 3
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x003a
            com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer r4 = r8.f10276a     // Catch: all -> 0x003a
            if (r4 != 0) goto L_0x0011
            java.lang.String r4 = "[parseLegacyOptimizationState], fileExtendedContainer is null, return -1 "
            com.oplus.aiunit.vision.kg8.G(r3, r0, r4)     // Catch: all -> 0x003a
            goto L_0x0049
        L_0x0011:
            java.lang.String r5 = "group.photo.galleryinfo"
            byte[] r4 = r4.getExtensionData(r5)     // Catch: all -> 0x003a
            if (r4 != 0) goto L_0x001f
            java.lang.String r4 = "[parseLegacyOptimizationState], extensionData does not exist, return -1 "
            com.oplus.aiunit.vision.kg8.G(r3, r0, r4)     // Catch: all -> 0x003a
            goto L_0x0049
        L_0x001f:
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.wrap(r4)     // Catch: all -> 0x003a
            java.nio.ByteOrder r5 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch: all -> 0x003a
            java.nio.ByteBuffer r4 = r4.order(r5)     // Catch: all -> 0x003a
            int r5 = r4.getInt()     // Catch: all -> 0x003a
            int r4 = r4.getInt()     // Catch: all -> 0x003a
            com.oplus.aiunit.vision.bc9 r6 = new com.oplus.aiunit.vision.bc9     // Catch: all -> 0x003a
            r6.<init>(r4, r5)     // Catch: all -> 0x003a
            com.oplus.aiunit.vision.kg8.c(r0, r2, r6)     // Catch: all -> 0x003a
            goto L_0x004a
        L_0x003a:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.Companion
            java.lang.Throwable r4 = com.oplus.aiunit.vision.vp1.c(r4)
            if (r4 == 0) goto L_0x0049
            java.lang.String r5 = "[parseLegacyOptimizationState] failed, e=: "
            r6 = 0
            com.oplus.aiunit.vision.v83.f(r5, r4, r0, r3, r6)
        L_0x0049:
            r4 = r1
        L_0x004a:
            java.lang.Integer r8 = r8.c()
            if (r8 == 0) goto L_0x007a
            int r8 = r8.intValue()
            com.oplus.aiunit.vision.nc9 r3 = new com.oplus.aiunit.vision.nc9
            r3.<init>(r1, r1)
            kotlin.jvm.internal.Ref$IntRef r5 = new kotlin.jvm.internal.Ref$IntRef
            r5.<init>()
            r5.element = r8
            r6 = r8 & 3
            if (r6 == 0) goto L_0x006a
            r7 = 1
            if (r6 == r7) goto L_0x0068
            goto L_0x006b
        L_0x0068:
            r1 = r7
            goto L_0x006b
        L_0x006a:
            r1 = 0
        L_0x006b:
            r3.b = r1
            int r1 = r8 >> 2
            r5.element = r1
            com.oplus.aiunit.vision.cc9 r1 = new com.oplus.aiunit.vision.cc9
            r1.<init>(r8, r3, r5)
            com.oplus.aiunit.vision.kg8.c(r0, r2, r1)
            goto L_0x0084
        L_0x007a:
            com.oplus.aiunit.vision.vb9 r8 = com.oplus.aiunit.vision.vb9.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r0, r3, r8)
            com.oplus.aiunit.vision.nc9 r3 = new com.oplus.aiunit.vision.nc9
            r3.<init>(r1, r1)
        L_0x0084:
            r3.f7534a = r4
            com.oplus.aiunit.vision.tb9$k r8 = new com.oplus.aiunit.vision.tb9$k
            r8.<init>(r3)
            com.oplus.aiunit.vision.kg8.c(r0, r2, r8)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tb9.Y0():com.oplus.aiunit.vision.nc9");
    }

    public final boolean a(wd9 wd9) {
        Intrinsics.checkNotNullParameter(wd9, "batchTransactionOperator");
        FileExtendedContainer fileExtendedContainer = this.f10276a;
        if (fileExtendedContainer == null) {
            kg8.H("GroupPhotoFileOperator", 3, rb9.INSTANCE);
            return false;
        }
        FileExtendedContainer.Editor editor = fileExtendedContainer.editor();
        if (editor == null) {
            kg8.G(3, "GroupPhotoFileOperator", "[batchResetItemData], editor is null, reset failed.");
            return false;
        } else if (!wd9.invoke((wd9) editor).booleanValue()) {
            kg8.G(3, "GroupPhotoFileOperator", "[batchResetItemData], batchOperateOK is false, reset failed.");
            return false;
        } else {
            boolean commit = editor.commit();
            kg8.c("GroupPhotoFileOperator", 5, new sb9(commit));
            return commit;
        }
    }

    public final byte[] a1() {
        byte[] extensionData;
        FileExtendedContainer fileExtendedContainer = this.f10276a;
        if (fileExtendedContainer == null) {
            kg8.G(3, "GroupPhotoFileOperator", "[parseOriginalFileFaceInfo], fileExtendedContainer is null, return null ");
            return null;
        } else if (fileExtendedContainer != null && (extensionData = fileExtendedContainer.getExtensionData("group.photo.info")) != null) {
            return extensionData;
        } else {
            kg8.G(3, "GroupPhotoFileOperator", "[parseOriginalFileFaceInfo], EXTENSION_KEY_GROUP_PHOTO_INFO is null, return null ");
            return null;
        }
    }

    public final Integer c() {
        Object obj;
        Integer num;
        byte[] extensionData;
        Integer num2 = null;
        try {
            Result.Companion companion = Result.Companion;
            if (this.f10276a == null) {
                kg8.G(3, "GroupPhotoFileOperator", "[getCompatOriginalStateCode], fileExtendedContainer is null, return null ");
            }
            FileExtendedContainer fileExtendedContainer = this.f10276a;
            if (fileExtendedContainer == null || (extensionData = fileExtendedContainer.getExtensionData("group.photo.galleryinfo.compat")) == null) {
                kg8.G(3, "GroupPhotoFileOperator", "[getCompatOriginalStateCode], extensionData does not exist, return null ");
                num = null;
            } else {
                ByteBuffer order = ByteBuffer.wrap(extensionData).order(ByteOrder.LITTLE_ENDIAN);
                int i2 = order.getInt();
                int i3 = order.getInt();
                kg8.c("GroupPhotoFileOperator", 5, new b(i3, i2));
                num = Integer.valueOf(i3);
            }
            obj = Result.m99constructorimpl(num);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            v83.f("[getCompatOriginalStateCode] failed, e=: ", r3, "GroupPhotoFileOperator", 3, null);
        }
        if (!Result.m105isFailureimpl(obj)) {
            num2 = obj;
        }
        return num2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        kg8.c("GroupPhotoFileOperator", 5, a.INSTANCE);
        FileExtendedContainer fileExtendedContainer = this.f10276a;
        if (fileExtendedContainer != null) {
            fileExtendedContainer.close();
        }
        this.f10276a = null;
    }

    public final GPVersion k() {
        boolean z;
        boolean z2;
        try {
            Result.Companion companion = Result.Companion;
            FileExtendedContainer fileExtendedContainer = this.f10276a;
            if (fileExtendedContainer == null) {
                kg8.G(3, "GroupPhotoFileOperator", "[getGPFileVersion], fileExtendedContainer is null, return INVALID_VERSION ");
                return GPVersion.INVALID_GP_VERSION;
            }
            byte[] extensionData = fileExtendedContainer.getExtensionData("group.photo.info");
            if (extensionData == null) {
                kg8.G(3, "GroupPhotoFileOperator", "[getGPFileVersion], extensionData [GROUP_PHOTO_INFO] does not exist, return INVALID_VERSION ");
                return GPVersion.INVALID_GP_VERSION;
            }
            float f2 = ByteBuffer.wrap(extensionData).order(ByteOrder.LITTLE_ENDIAN).getFloat();
            kg8.c("GroupPhotoFileOperator", 5, new c(f2));
            boolean z3 = true;
            if (f2 == 1.0f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return GPVersion.GP_VERSION_1_0;
            }
            if (f2 == 1.5f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                return GPVersion.GP_VERSION_1_5;
            }
            if (f2 != 2.0f) {
                z3 = false;
            }
            if (z3) {
                return GPVersion.GP_VERSION_2_0;
            }
            return GPVersion.INVALID_GP_VERSION;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                v83.f("[getGPFileVersion] failed, e=: ", c2, "GroupPhotoFileOperator", 3, null);
            }
            return GPVersion.INVALID_GP_VERSION;
        }
    }

    public final int m() {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            FileExtendedContainer fileExtendedContainer = this.f10276a;
            if (fileExtendedContainer == null) {
                kg8.G(3, "GroupPhotoFileOperator", "[getGroupPhotoExtraFrameCnt], fileExtendedContainer is null, return 0 ");
                return 0;
            }
            byte[] extensionData = fileExtendedContainer.getExtensionData("group.photo.extraframelist");
            if (extensionData == null) {
                kg8.G(3, "GroupPhotoFileOperator", "[getGroupPhotoExtraFrameCnt], extensionData does not exist, return 0 ");
                return 0;
            }
            short s = ByteBuffer.wrap(extensionData).order(ByteOrder.LITTLE_ENDIAN).getShort();
            kg8.c("GroupPhotoFileOperator", 5, new d(s, currentTimeMillis));
            return s;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                v83.f("[getGroupPhotoExtraFrameCnt] failed, return 0. e=: ", c2, "GroupPhotoFileOperator", 3, null);
            }
            return 0;
        }
    }

    public final boolean n(Context context, Uri uri, OpenFileMode openFileMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(openFileMode, "openFileMode");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
        boolean dataSource = fileExtendedContainer.setDataSource(context, uri, openFileMode);
        booleanRef.element = dataSource;
        if (!dataSource) {
            kg8.c("GroupPhotoFileOperator", 5, new e(fileExtendedContainer, booleanRef));
        }
        this.f10276a = fileExtendedContainer;
        return booleanRef.element;
    }

    public final fb9 n0() {
        byte[] extensionData;
        long currentTimeMillis = System.currentTimeMillis();
        FileExtendedContainer fileExtendedContainer = this.f10276a;
        if (fileExtendedContainer == null) {
            kg8.G(3, "GroupPhotoFileOperator", "<parseDeviceInfo>, fileExtendedContainer is null, return null ");
            return null;
        } else if (fileExtendedContainer == null || (extensionData = fileExtendedContainer.getExtensionData("group.photo.device")) == null) {
            kg8.G(3, "GroupPhotoFileOperator", "<parseDeviceInfo>, EXTENSION_KEY_GROUP_PHOTO_DEVICE_INFO does not exist, return null ");
            return null;
        } else {
            gb9 gb9 = new gb9();
            gb9.setByteBuffer(ByteBuffer.wrap(extensionData).order(ByteOrder.LITTLE_ENDIAN), 0);
            float c2 = gb9.f4506a.c();
            boolean c3 = gb9.b.c();
            String c4 = gb9.c.c();
            Intrinsics.checkNotNullExpressionValue(c4, "get(...)");
            fb9 fb9 = new fb9(c2, c4, c3);
            kg8.c("GroupPhotoFileOperator", 3, new j(fb9, currentTimeMillis));
            return fb9;
        }
    }

    public final boolean q1(FileExtendedContainer.Editor editor) {
        Boolean bool;
        FileExtendedContainer.Editor editor2;
        Intrinsics.checkNotNullParameter(editor, "editor");
        FileExtendedContainer fileExtendedContainer = this.f10276a;
        if (fileExtendedContainer == null || (editor2 = fileExtendedContainer.editor()) == null) {
            bool = null;
        } else {
            bool = Boolean.valueOf(editor2.removeExtensionData("group.photo.extraframelist"));
        }
        if (bool == null) {
            kg8.s("GroupPhotoFileOperator", 3, null, l.INSTANCE, 4);
            return false;
        }
        kg8.c("GroupPhotoFileOperator", 5, new m(bool));
        return bool.booleanValue();
    }

    public final boolean s(Context context, String str, OpenFileMode openFileMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(openFileMode, "openFileMode");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
        boolean dataSource = FileExtendedContainerExtKt.setDataSource(fileExtendedContainer, context, str, -1, openFileMode);
        booleanRef.element = dataSource;
        if (!dataSource) {
            kg8.c("GroupPhotoFileOperator", 5, new f(fileExtendedContainer, booleanRef));
        }
        this.f10276a = fileExtendedContainer;
        return booleanRef.element;
    }

    public final ArrayList t0() {
        FileExtendedContainer fileExtendedContainer = this.f10276a;
        if (fileExtendedContainer == null) {
            kg8.H("GroupPhotoFileOperator", 3, wb9.INSTANCE);
            return null;
        }
        byte[] extensionData = fileExtendedContainer.getExtensionData("group.photo.extraframelist");
        if (extensionData == null) {
            kg8.H("GroupPhotoFileOperator", 3, zb9.INSTANCE);
            return null;
        }
        ByteBuffer order = ByteBuffer.wrap(extensionData).order(ByteOrder.LITTLE_ENDIAN);
        try {
            Result.Companion companion = Result.Companion;
            short s = order.getShort();
            ArrayList arrayList = new ArrayList(s);
            Ref.LongRef longRef = new Ref.LongRef();
            for (int i2 = 0; i2 < s; i2++) {
                int i3 = order.getInt();
                byte[] bArr = new byte[i3];
                arrayList.add(bArr);
                order.get(bArr, 0, i3);
                longRef.element += (long) i3;
            }
            kg8.c("GroupPhotoFileOperator", 5, new xb9(s, arrayList, longRef));
            return arrayList;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.s("GroupPhotoFileOperator", 3, null, new yb9(c2), 4);
            }
            return null;
        }
    }
}
