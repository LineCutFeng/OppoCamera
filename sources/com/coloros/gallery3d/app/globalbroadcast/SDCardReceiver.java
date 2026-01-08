package com.coloros.gallery3d.app.globalbroadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.storage.StorageVolume;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.coloros.gallery3d.app.globalbroadcast.SDCardReceiver;
import com.heytap.addon.os.OplusUsbEnvironment;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.i8j;
import com.oplus.aiunit.vision.j8j;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n8n;
import com.oplus.aiunit.vision.ojc;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes5.dex */
public class SDCardReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f1284a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        kg8.e("SDCardReceiver", "onReceive action:" + action, null);
        e01.i().Q();
        String str = OplusEnvironment.f14065a;
        Context context2 = zt4.f13129a;
        String str2 = n8n.f7492a;
        Intrinsics.checkNotNullParameter(context2, "context");
        j8j.b = OplusUsbEnvironment.getExternalSdState(context2);
        if ("android.intent.action.MEDIA_EJECT".equals(action) || "android.intent.action.MEDIA_UNMOUNTED".equals(action)) {
            LinkedList<ojc> linkedList = j8j.f5803a;
            synchronized (linkedList) {
                if (linkedList.size() > 0) {
                    Unit unit = Unit.INSTANCE;
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new i8j(null), 2, null);
                }
            }
            BuildersKt.launch(y41.f12395a, tfj.h(Dispatchers.INSTANCE), CoroutineStart.DEFAULT, new Function2(false) { // from class: com.oplus.aiunit.vision.k8j

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ boolean f6225a;

                {
                    this.f6225a = r1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ArrayList arrayList;
                    String str3;
                    boolean z = this.f6225a;
                    CoroutineScope coroutineScope = (CoroutineScope) obj;
                    Continuation continuation = (Continuation) obj2;
                    int i = SDCardReceiver.f1284a;
                    String str4 = OplusEnvironment.f14065a;
                    Context context3 = zt4.f13129a;
                    Intrinsics.checkNotNullParameter(context3, "context");
                    OplusEnvironment.c = OplusUsbEnvironment.getExternalPath(context3);
                    StringBuilder sb = new StringBuilder("notifySDCardChange, mFirstLoad = ");
                    sb.append(OplusEnvironment.d);
                    sb.append(", sExternalPath = ");
                    zr2.e(sb, OplusEnvironment.c, "OplusEnvironment", null);
                    if (OplusEnvironment.d) {
                        OplusEnvironment.d = false;
                    }
                    if (OplusEnvironment.c == null && !OplusEnvironment.s()) {
                        StorageVolume[] l = OplusEnvironment.l();
                        if (l == null || l.length <= 0) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList();
                            for (StorageVolume storageVolume : l) {
                                try {
                                    str3 = ycl.b(storageVolume);
                                } catch (Exception e) {
                                    kg8.o("OplusEnvironment", "getVolumeList: ", e);
                                    str3 = null;
                                }
                                kg8.F("OplusEnvironment", "path = " + str3);
                                if (str3 != null && OplusEnvironment.f14065a.equals(storageVolume.getState())) {
                                    arrayList.add(new tt7(str3));
                                }
                            }
                        }
                        kg8.e("OplusEnvironment", "notifySDCardChange, singleVolume = " + OplusEnvironment.s() + ", list = " + arrayList, null);
                        OplusEnvironment.d = true;
                    }
                    eg2.f3672a = null;
                    eg2.b = null;
                    eg2.c = null;
                    eg2.d = null;
                    zb0 q = zb0.q();
                    q.getClass();
                    synchronized (zb0.class) {
                        q.e();
                        q.E();
                        g48.p().getClass();
                        if (g48.q != null) {
                            g48.q.e();
                        }
                        q.C.getContentResolver().notifyChange(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null);
                    }
                    yka yka = (yka) ((GalleryApplication) zt4.f13129a).a(yka.class);
                    if (yka != null) {
                        yka.H0(amj.l);
                        yfa.b(yka);
                    }
                    if (z) {
                        q45 q45 = j45.e;
                        synchronized (q45.f8805a) {
                            String f = OplusEnvironment.f();
                            if (TextUtils.isEmpty(f) || f.equals("external")) {
                                f = null;
                            }
                            if (!TextUtils.isEmpty(f)) {
                                Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                                Uri uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                                Uri contentUri = MediaStore.Images.Media.getContentUri(f);
                                Uri contentUri2 = MediaStore.Video.Media.getContentUri(f);
                                Intrinsics.checkNotNull(contentUri);
                                Intrinsics.checkNotNull(contentUri2);
                                q45.c(contentUri, contentUri2);
                                Intrinsics.checkNotNull(uri);
                                q45.a(uri, contentUri);
                                Intrinsics.checkNotNull(uri2);
                                q45.a(uri2, contentUri2);
                                Unit unit2 = Unit.INSTANCE;
                            }
                        }
                    }
                    return null;
                }
            });
        } else if ("android.intent.action.MEDIA_MOUNTED".equals(action)) {
            BuildersKt.launch(y41.f12395a, tfj.h(Dispatchers.INSTANCE), CoroutineStart.DEFAULT, new Function2(true) { // from class: com.oplus.aiunit.vision.k8j

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ boolean f6225a;

                {
                    this.f6225a = r1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ArrayList arrayList;
                    String str3;
                    boolean z = this.f6225a;
                    CoroutineScope coroutineScope = (CoroutineScope) obj;
                    Continuation continuation = (Continuation) obj2;
                    int i = SDCardReceiver.f1284a;
                    String str4 = OplusEnvironment.f14065a;
                    Context context3 = zt4.f13129a;
                    Intrinsics.checkNotNullParameter(context3, "context");
                    OplusEnvironment.c = OplusUsbEnvironment.getExternalPath(context3);
                    StringBuilder sb = new StringBuilder("notifySDCardChange, mFirstLoad = ");
                    sb.append(OplusEnvironment.d);
                    sb.append(", sExternalPath = ");
                    zr2.e(sb, OplusEnvironment.c, "OplusEnvironment", null);
                    if (OplusEnvironment.d) {
                        OplusEnvironment.d = false;
                    }
                    if (OplusEnvironment.c == null && !OplusEnvironment.s()) {
                        StorageVolume[] l = OplusEnvironment.l();
                        if (l == null || l.length <= 0) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList();
                            for (StorageVolume storageVolume : l) {
                                try {
                                    str3 = ycl.b(storageVolume);
                                } catch (Exception e) {
                                    kg8.o("OplusEnvironment", "getVolumeList: ", e);
                                    str3 = null;
                                }
                                kg8.F("OplusEnvironment", "path = " + str3);
                                if (str3 != null && OplusEnvironment.f14065a.equals(storageVolume.getState())) {
                                    arrayList.add(new tt7(str3));
                                }
                            }
                        }
                        kg8.e("OplusEnvironment", "notifySDCardChange, singleVolume = " + OplusEnvironment.s() + ", list = " + arrayList, null);
                        OplusEnvironment.d = true;
                    }
                    eg2.f3672a = null;
                    eg2.b = null;
                    eg2.c = null;
                    eg2.d = null;
                    zb0 q = zb0.q();
                    q.getClass();
                    synchronized (zb0.class) {
                        q.e();
                        q.E();
                        g48.p().getClass();
                        if (g48.q != null) {
                            g48.q.e();
                        }
                        q.C.getContentResolver().notifyChange(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null);
                    }
                    yka yka = (yka) ((GalleryApplication) zt4.f13129a).a(yka.class);
                    if (yka != null) {
                        yka.H0(amj.l);
                        yfa.b(yka);
                    }
                    if (z) {
                        q45 q45 = j45.e;
                        synchronized (q45.f8805a) {
                            String f = OplusEnvironment.f();
                            if (TextUtils.isEmpty(f) || f.equals("external")) {
                                f = null;
                            }
                            if (!TextUtils.isEmpty(f)) {
                                Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                                Uri uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                                Uri contentUri = MediaStore.Images.Media.getContentUri(f);
                                Uri contentUri2 = MediaStore.Video.Media.getContentUri(f);
                                Intrinsics.checkNotNull(contentUri);
                                Intrinsics.checkNotNull(contentUri2);
                                q45.c(contentUri, contentUri2);
                                Intrinsics.checkNotNull(uri);
                                q45.a(uri, contentUri);
                                Intrinsics.checkNotNull(uri2);
                                q45.a(uri2, contentUri2);
                                Unit unit2 = Unit.INSTANCE;
                            }
                        }
                    }
                    return null;
                }
            });
        }
    }
}
