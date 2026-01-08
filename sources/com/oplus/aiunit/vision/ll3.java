package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.gm;
import com.oplus.aiunit.vision.j2l;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import com.oplus.gallery.business_lib.cloud.TransferPriority;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CloudMediaBitmapRequester.kt */
@SourceDebugExtension({"SMAP\nCloudMediaBitmapRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudMediaBitmapRequester.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/bitmap/CloudMediaBitmapRequester\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,268:1\n13309#2,2:269\n*S KotlinDebug\n*F\n+ 1 CloudMediaBitmapRequester.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/bitmap/CloudMediaBitmapRequester\n*L\n239#1:269,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ll3 extends sl {
    public final Lifecycle x;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ll3(Context context, swb swb, rxi rxi, z1a z1a, g5a g5a, c7a c7a, k5a k5a, Lifecycle lifecycle) {
        super(context, swb, rxi, z1a, g5a, c7a, k5a, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(swb, "key");
        Intrinsics.checkNotNullParameter(rxi, "options");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        this.x = lifecycle;
    }

    @Override // com.oplus.aiunit.vision.gm
    public final String f() {
        return "CloudMediaBitmapRequester";
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:82:0x003d */
    @Override // com.oplus.aiunit.vision.gm
    public final Bitmap j() {
        DownloadSpec downloadSpec;
        Object obj;
        Bitmap bitmap;
        DownloadSpec downloadSpec2;
        boolean z;
        Bitmap bitmap2;
        boolean z2 = false;
        if (this.b.f10117a.G() == 1) {
            int e = m6m.e(this.c.f9686a);
            Object first = ArraysKt.first(DownloadSpec.values());
            DownloadSpec[] values = DownloadSpec.values();
            int length = values.length;
            int i = 0;
            Object obj2 = first;
            while (true) {
                if (i >= length) {
                    downloadSpec = (DownloadSpec) obj2;
                    break;
                }
                downloadSpec = values[i];
                if (((float) downloadSpec.getThumbSize()) * 1.2f >= ((float) e)) {
                    break;
                }
                i++;
                obj2 = downloadSpec;
            }
        } else {
            downloadSpec = DownloadSpec.THUMB;
        }
        Bitmap bitmap3 = null;
        if (this.i) {
            kg8.e("CloudMediaBitmapRequester", "[requestSource] " + this.b + " bestDownloadSpec=" + downloadSpec, null);
        }
        qwb qwb = this.b.f10117a;
        String str = qwb.G;
        if (str == null) {
            kg8.o("CloudMediaBitmapRequester", "[requestSource] miss cloudGlobalId", null);
            return null;
        }
        String str2 = qwb.H;
        if (str2 == null) {
            kg8.o("CloudMediaBitmapRequester", "[requestSource] miss cloudFileId", null);
            return null;
        }
        String str3 = qwb.O;
        if (str3 == null) {
            kg8.o("CloudMediaBitmapRequester", "[requestSource] miss fileMD5", null);
            return null;
        }
        hu2 y0 = e01.c().y0(str);
        if (y0 != null) {
            if (this.i) {
                kg8.e("CloudMediaBitmapRequester", "[requestSource] " + this.b + " found cache file " + y0, null);
            }
            if (y0.b.compareTo(downloadSpec) >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.c.h.a(j2l.c.b)) {
                String f = y0.f5227a.f();
                Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
                bitmap2 = b(new gm.h(f, null, 0, 22), z);
            } else {
                bitmap2 = null;
            }
            if (!z) {
                obj = y0.b.getNext();
            } else {
                obj = null;
            }
            bitmap = bitmap2;
            z2 = true;
        } else {
            if (this.i) {
                kg8.e("CloudMediaBitmapRequester", "[requestSource] " + this.b + " not found cache file", null);
            }
            obj = ArraysKt.first(DownloadSpec.values());
            bitmap = null;
        }
        if (!this.c.h.a(j2l.b.b) || (downloadSpec2 = (DownloadSpec) obj) == null) {
            return bitmap;
        }
        if (this.i) {
            StringBuilder sb = new StringBuilder("[requestSource] ");
            sb.append(this.b);
            sb.append(" download ");
            sb.append(obj);
            sb.append(" asyncDownload=");
            k3c.a(sb, z2, "CloudMediaBitmapRequester", null);
        }
        if (z2) {
            o(str2, str3, downloadSpec2);
            return bitmap;
        }
        Object obj3 = new Object();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        long currentTimeMillis = System.currentTimeMillis();
        kl3 kl3 = new kl3(this, objectRef, obj3);
        e01.c().O(kl3);
        o(str2, str3, downloadSpec2);
        if (objectRef.element == 0) {
            synchronized (obj3) {
                obj3.wait(1000);
                Unit unit = Unit.INSTANCE;
            }
        }
        e01.c().D(kl3);
        if (this.i) {
            kg8.e("CloudMediaBitmapRequester", "[downloadSync] " + this.b + " download finish cost=" + (System.currentTimeMillis() - currentTimeMillis), null);
        }
        Uri uri = (Uri) objectRef.element;
        swb swb = this.b;
        if (uri != null) {
            bitmap3 = b(new gm.h(swb.c(), uri, (int) oc7.i(uri), 16), true);
        } else {
            boolean z3 = true;
            hu2 y02 = e01.c().y0(str);
            if (y02 != null) {
                if (y02.b.compareTo(downloadSpec) < 0) {
                    z3 = false;
                }
                String f2 = y02.f5227a.f();
                Intrinsics.checkNotNullExpressionValue(f2, "getAbsolutePath(...)");
                bitmap3 = b(new gm.h(f2, null, 0, 22), z3);
            } else {
                kg8.o("CloudMediaBitmapRequester", "[decodeBitmap] " + swb + " no cache file", null);
            }
        }
        return bitmap3;
    }

    public final void o(String str, String str2, DownloadSpec downloadSpec) {
        TransferPriority transferPriority;
        ICloudSyncProxyDM c = e01.c();
        swb swb = this.b;
        int z = swb.f10117a.z();
        qwb qwb = swb.f10117a;
        String str3 = qwb.G;
        Intrinsics.checkNotNullExpressionValue(str3, "getCloudGlobalId(...)");
        String c2 = swb.c();
        int i = qwb.Q;
        int i2 = qwb.R;
        int G = qwb.G();
        long j = qwb.P;
        String f = swb.f();
        boolean z2 = qwb.S;
        if (m6m.i(this.c.f9686a)) {
            transferPriority = TransferPriority.HIGH;
        } else {
            transferPriority = TransferPriority.DEFAULT;
        }
        int F0 = c.F0(new rs5(z, str3, str, c2, str2, i, i2, G, j, f, z2, downloadSpec, transferPriority));
        Lifecycle lifecycle = this.x;
        if (lifecycle != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable(this, F0) { // from class: com.oplus.aiunit.vision.il3
                public final /* synthetic */ ll3 b;
                public final /* synthetic */ int c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Lifecycle lifecycle2 = Lifecycle.this;
                    Intrinsics.checkNotNullParameter(lifecycle2, "$it");
                    ll3 ll3 = this.b;
                    Intrinsics.checkNotNullParameter(ll3, "this$0");
                    lifecycle2.addObserver(
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0016: INVOKE  
                          (r1v0 'lifecycle2' androidx.lifecycle.Lifecycle)
                          (wrap: com.oplus.gallery.framework.abilities.resourcing.requester.bitmap.CloudMediaBitmapRequester$addObserverForCancelDownload$1$1$1 : 0x0013: CONSTRUCTOR  (r0v2 com.oplus.gallery.framework.abilities.resourcing.requester.bitmap.CloudMediaBitmapRequester$addObserverForCancelDownload$1$1$1 A[REMOVE]) = 
                          (r2v0 'll3' com.oplus.aiunit.vision.ll3)
                          (wrap: int : 0x0011: IGET  (r3v1 int A[REMOVE]) = (r3v0 'this' com.oplus.aiunit.vision.il3 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.il3.c int)
                         call: com.oplus.gallery.framework.abilities.resourcing.requester.bitmap.CloudMediaBitmapRequester$addObserverForCancelDownload$1$1$1.<init>(com.oplus.aiunit.vision.ll3, int):void type: CONSTRUCTOR)
                         type: VIRTUAL call: androidx.lifecycle.Lifecycle.addObserver(androidx.lifecycle.LifecycleObserver):void in method: com.oplus.aiunit.vision.il3.run():void, file: classes9.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                        	at java.base/java.util.ArrayList.forEach(Unknown Source)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.framework.abilities.resourcing.requester.bitmap.CloudMediaBitmapRequester$addObserverForCancelDownload$1$1$1, state: NOT_LOADED
                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                        	... 15 more
                        */
                    /*
                        this = this;
                        java.lang.String r0 = "$it"
                        androidx.lifecycle.Lifecycle r1 = androidx.lifecycle.Lifecycle.this
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                        java.lang.String r0 = "this$0"
                        com.oplus.aiunit.vision.ll3 r2 = r3.b
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                        com.oplus.gallery.framework.abilities.resourcing.requester.bitmap.CloudMediaBitmapRequester$addObserverForCancelDownload$1$1$1 r0 = new com.oplus.gallery.framework.abilities.resourcing.requester.bitmap.CloudMediaBitmapRequester$addObserverForCancelDownload$1$1$1
                        int r3 = r3.c
                        r0.<init>(r2, r3)
                        r1.addObserver(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.il3.run():void");
                }
            });
        }
        k5a k5a = this.g;
        if (k5a != null) {
            k5a.c(new gga(F0) { // from class: com.oplus.aiunit.vision.jl3
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.gga
                public final void onCancel() {
                    ll3 ll3 = ll3.this;
                    Intrinsics.checkNotNullParameter(ll3, "this$0");
                    if (ll3.i) {
                        kg8.e("CloudMediaBitmapRequester", "[onCancel] cancel download " + ll3.b, null);
                    }
                    e01.c().c1(this.b);
                }
            });
        }
    }
}
