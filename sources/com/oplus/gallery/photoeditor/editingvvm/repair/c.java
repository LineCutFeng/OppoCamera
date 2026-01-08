package com.oplus.gallery.photoeditor.editingvvm.repair;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.e87;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.r0m;
import com.oplus.aiunit.vision.syi;
import com.oplus.aiunit.vision.tq4;
import com.oplus.aiunit.vision.x41;
import com.oplus.aiunit.vision.yae;
import com.oplus.aiunit.vision.ydb;
import com.oplus.aiunit.vision.zae;
import com.oplus.gallery.photoeditor.editingvvm.repair.ocloud.paramsencrypt.vo.WrappedParamsRequest;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import java.util.Iterator;

/* compiled from: AiRepairEditor.java */
/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15008a;
    public final e87 b;

    /* compiled from: AiRepairEditor.java */
    /* loaded from: classes10.dex */
    public class a implements AbstractC0958c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ yae f15009a;
        public final /* synthetic */ zae b;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(yae yae, zae zae) {
            this.f15009a = yae;
            this.b = zae;
        }
    }

    /* compiled from: AiRepairEditor.java */
    /* loaded from: classes10.dex */
    public class b implements x41<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ zae f15010a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b(zae zae) {
            this.f15010a = zae;
        }

        @Override // com.oplus.aiunit.vision.x41
        public final void onFailed(int i, String str) {
            if (i == 399) {
                kg8.n("AiRepairEditor", "onFailed, requestCache, Key expired!");
                i = c.a(c.this, i, str);
            }
            this.f15010a.onFail(i, str);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.x41
        public final void onSuccess(Bitmap bitmap) {
            kg8.d("AiRepairEditor", "onSuccess, requestCache");
            System.currentTimeMillis();
            c.this.getClass();
            this.f15010a.onFinish(bitmap);
        }
    }

    /* compiled from: AiRepairEditor.java */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.repair.c$c  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public interface AbstractC0958c {
    }

    public c(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f15008a = applicationContext;
        this.b = new e87(applicationContext);
    }

    public static int a(c cVar, int i, String str) {
        syi syi;
        cVar.getClass();
        if (TextUtils.isEmpty(str) || (syi = (syi) ydb.b(str, new TypeToken<syi<tq4>>() { // from class: com.oplus.gallery.photoeditor.editingvvm.repair.AiRepairEditor$9
        })) == null || syi.a() == null) {
            return i;
        }
        if (cVar.b.d((tq4) syi.a())) {
            return AnalyticsListener.EVENT_DRM_KEYS_RESTORED;
        }
        return i;
    }

    public final void b() {
        WrappedParamsRequest wrappedParamsRequest = this.b.d;
        if (wrappedParamsRequest == null) {
            kg8.n("EncryptProtocol", "setEncryptedBytes. mParamsRequest is null.");
        } else {
            wrappedParamsRequest.setEncryptedBytes(null);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0061  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(java.lang.String r12, com.oplus.aiunit.vision.yae r13) {
        /*
            r11 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "requestCache, imagePath="
            r0.<init>(r1)
            r0.append(r12)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "AiRepairEditor"
            r2 = 0
            com.oplus.aiunit.vision.kg8.e(r1, r0, r2)
            java.lang.System.currentTimeMillis()
            java.lang.System.currentTimeMillis()
            com.oplus.aiunit.vision.e87 r0 = r11.b
            com.oplus.aiunit.vision.e87$a r3 = r0.c
            java.lang.String r4 = "EncryptProtocol"
            if (r3 != 0) goto L_0x0028
            java.lang.String r12 = "getPhotoId, config is null, return"
            com.oplus.aiunit.vision.kg8.e(r4, r12, r2)
            goto L_0x0033
        L_0x0028:
            boolean r3 = com.oplus.aiunit.vision.pv7.w(r12)
            if (r3 != 0) goto L_0x0035
            java.lang.String r12 = "getPhotoId, file not exist, return"
            com.oplus.aiunit.vision.kg8.e(r4, r12, r2)
        L_0x0033:
            r12 = r2
            goto L_0x004b
        L_0x0035:
            com.oplus.aiunit.vision.tt7 r3 = new com.oplus.aiunit.vision.tt7
            r3.<init>(r12)
            java.lang.String r12 = com.oplus.aiunit.vision.mhc.a(r3)
            java.lang.StringBuilder r12 = com.oplus.aiunit.vision.wdo.a(r12)
            java.lang.String r3 = r0.f3577a
            r12.append(r3)
            java.lang.String r12 = r12.toString()
        L_0x004b:
            com.oplus.aiunit.vision.zae r3 = new com.oplus.aiunit.vision.zae
            r3.<init>(r13)
            boolean r13 = com.oplus.aiunit.vision.fkl.a()
            if (r13 != 0) goto L_0x0061
            r11 = 1026(0x402, float:1.438E-42)
            r3.onFail(r11, r2)
            java.lang.String r11 = "requestCache, isAddressValid not"
            com.oplus.aiunit.vision.kg8.K(r1, r11, r2)
            return
        L_0x0061:
            boolean r13 = android.text.TextUtils.isEmpty(r12)
            if (r13 == 0) goto L_0x0072
            r11 = 1029(0x405, float:1.442E-42)
            r3.onFail(r11, r2)
            java.lang.String r11 = "requestCache, photoId is null"
            com.oplus.aiunit.vision.kg8.K(r1, r11, r2)
            return
        L_0x0072:
            java.nio.charset.Charset r13 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r12 = r12.getBytes(r13)
            int r12 = r0.c(r12)
            java.lang.String r13 = "requestCache, code = "
            com.oplus.aiunit.vision.sum.a(r13, r12, r1, r2)
            if (r12 == 0) goto L_0x0096
            r3.onFail(r12, r2)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r13)
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            com.oplus.aiunit.vision.kg8.o(r1, r11, r2)
            return
        L_0x0096:
            android.content.Context r12 = r11.f15008a
            r13 = r12
            com.oplus.gallery.framework.app.GalleryApplication r13 = (com.oplus.gallery.framework.app.GalleryApplication) r13
            java.lang.Class<com.oplus.gallery.framework.abilities.download.IDownloadAbility> r5 = com.oplus.gallery.framework.abilities.download.IDownloadAbility.class
            java.lang.AutoCloseable r13 = r13.a(r5)
            com.oplus.gallery.framework.abilities.download.IDownloadAbility r13 = (com.oplus.gallery.framework.abilities.download.IDownloadAbility) r13
            if (r13 != 0) goto L_0x00b3
            r11.b()
            r11 = 1036(0x40c, float:1.452E-42)
            r3.onFail(r11, r2)
            java.lang.String r11 = "requestCache, DOWNLOAD_ABILITY_NOT_EXIST"
            com.oplus.aiunit.vision.kg8.o(r1, r11, r2)
            return
        L_0x00b3:
            com.oplus.gallery.photoeditor.editingvvm.repair.ocloud.paramsencrypt.vo.WrappedParamsRequest r1 = r0.d
            if (r1 != 0) goto L_0x00be
            java.lang.String r1 = "getEncryptedBytes. mParamsRequest is null."
            com.oplus.aiunit.vision.kg8.n(r4, r1)
            r1 = r2
            goto L_0x00c2
        L_0x00be:
            byte[] r1 = r1.getEncryptedBytes()
        L_0x00c2:
            if (r1 != 0) goto L_0x00ca
            r11 = 1030(0x406, float:1.443E-42)
            r3.onFail(r11, r2)
            return
        L_0x00ca:
            r2 = 2
            java.lang.Long[] r2 = new java.lang.Long[r2]
            com.oplus.aiunit.vision.t80 r10 = new com.oplus.aiunit.vision.t80
            android.content.Context r5 = r11.f15008a
            com.oplus.aiunit.vision.ghd r6 = new com.oplus.aiunit.vision.ghd
            r6.<init>()
            java.lang.String r7 = com.oplus.aiunit.vision.qpj.a(r1)
            java.util.HashMap r8 = r0.b()
            com.oplus.aiunit.vision.y80 r9 = new com.oplus.aiunit.vision.y80
            r9.<init>(r11, r2)
            r4 = r10
            r4.<init>(r5, r6, r7, r8, r9)
            com.oplus.gallery.photoeditor.editingvvm.repair.c$b r0 = new com.oplus.gallery.photoeditor.editingvvm.repair.c$b
            r0.<init>(r3)
            r13.Y(r12, r0, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.repair.c.c(java.lang.String, com.oplus.aiunit.vision.yae):void");
    }

    public final void d(Bitmap bitmap, yae yae) {
        System.currentTimeMillis();
        zae zae = new zae(yae);
        a aVar = new a(yae, zae);
        kg8.e("AiRepairEditor", "imageProcess. begin", null);
        if (bitmap == null) {
            zae.onFail(AnalyticsListener.EVENT_RENDERED_FIRST_FRAME, null);
            kg8.o("AiRepairEditor", "initParamsRequest.  code = 1027", null);
            return;
        }
        r0m.a().b(this, new a(this, bitmap), new b(this, aVar));
    }

    public final void e() {
        b();
        r0m a2 = r0m.a();
        synchronized (a2) {
            Iterator<Runnable> it = a2.c.getQueue().iterator();
            while (it.hasNext()) {
                Runnable next = it.next();
                if (next instanceof r0m.f) {
                    r0m.f fVar = (r0m.f) next;
                    if (equals(fVar.k)) {
                        if (!fVar.f) {
                            fVar.g = true;
                        }
                        fVar.d();
                        it.remove();
                    }
                }
            }
        }
    }
}
