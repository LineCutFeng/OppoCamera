package com.oplus.gallery.framework.abilities.ocloudsync;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.oplus.aiunit.vision.au3;
import com.oplus.aiunit.vision.av3;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yxh;
import com.oplus.aiunit.vision.zr2;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.framework.datatmp.R$array;
import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CloudSyncTriggerReceiver.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/CloudSyncTriggerReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCloudSyncTriggerReceiver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSyncTriggerReceiver.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/CloudSyncTriggerReceiver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n1#2:160\n*E\n"})
/* loaded from: classes9.dex */
public final class CloudSyncTriggerReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final a f14168a = new a();
    public static final CloudSyncTriggerReceiver b = new CloudSyncTriggerReceiver();

    /* compiled from: CloudSyncTriggerReceiver.kt */
    @SourceDebugExtension({"SMAP\nCloudSyncTriggerReceiver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSyncTriggerReceiver.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/CloudSyncTriggerReceiver$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n1#2:160\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {
        @JvmStatic
        public static void a(Context context) {
            Object obj;
            Intrinsics.checkNotNullParameter(context, "context");
            if (!au3.d().g(false, false)) {
                kg8.o("CloudSyncTriggerReceiver", "[registerReceiver] album sync not enable", null);
                return;
            }
            try {
                Result.Companion companion = Result.Companion;
                nf2 nf2 = nf2.f7573a;
                CloudSyncTriggerReceiver cloudSyncTriggerReceiver = CloudSyncTriggerReceiver.b;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction((String) y11.a.i.getValue());
                intentFilter.addAction((String) y11.a.j.getValue());
                intentFilter.addAction("android.hardware.action.NEW_PICTURE");
                intentFilter.addAction("android.hardware.action.NEW_VIDEO");
                intentFilter.addCategory("android.intent.category.DEFAULT");
                intentFilter.addDataType(VideoUtils.IMAGE_UNSPECIFIED);
                intentFilter.addDataType(VideoUtils.VIDEO_UNSPECIFIED);
                Unit unit = Unit.INSTANCE;
                nf2.getClass();
                nf2.e(context, cloudSyncTriggerReceiver, intentFilter);
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction((String) y11.a.h.getValue());
                obj = Result.m99constructorimpl(nf2.e(context, cloudSyncTriggerReceiver, intentFilter2));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r5 = Result.m102exceptionOrNullimpl(obj);
            if (r5 != null) {
                kg8.o("CloudSyncTriggerReceiver", "[registerReceiver] error:", r5);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v10, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r6v16, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r6v29, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v26, types: [T, java.lang.String] */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        boolean z4 = false;
        if (!au3.d().g(false, false)) {
            kg8.e("CloudSyncTriggerReceiver", "[onReceive] album sync not enable", null);
        } else if (!e01.h().k()) {
            kg8.A("CloudSyncTriggerReceiver", "[onReceive] is recycle upgrade not end");
        } else {
            String action = intent.getAction();
            String str2 = "";
            if (action == null) {
                action = str2;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            if (Intrinsics.areEqual("android.hardware.action.NEW_PICTURE", action) || Intrinsics.areEqual("android.hardware.action.NEW_VIDEO", action) || Intrinsics.areEqual((String) y11.a.i.getValue(), action) || Intrinsics.areEqual((String) y11.a.j.getValue(), action)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                objectRef.element = "sync_incr";
                objectRef2.element = "sync_type_new_photo_and_video";
            } else if (Intrinsics.areEqual((String) y11.a.h.getValue(), action)) {
                String g = p7b.g(intent, "DATA");
                T t = g;
                if (g == null) {
                    t = str2;
                }
                objectRef.element = t;
                String g2 = p7b.g(intent, "TYPE");
                T t2 = str2;
                if (g2 != null) {
                    t2 = g2;
                }
                objectRef2.element = t2;
                Object obj = objectRef.element;
                String str3 = (String) obj;
                f14168a.getClass();
                String[] stringArray = context.getResources().getStringArray(R$array.model_srceenshots_folders);
                Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                int length = stringArray.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        str = null;
                        break;
                    }
                    str = stringArray[i];
                    Intrinsics.checkNotNull(str);
                    if (StringsKt__StringsKt.contains$default(str3, str, false, 2, (Object) null)) {
                        break;
                    }
                    i++;
                }
                if (str == null || str.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!(!z2)) {
                    obj = null;
                }
                if (((String) obj) != null) {
                    objectRef.element = "sync_incr";
                    objectRef2.element = "sync_type_screen_shot";
                }
                if (((CharSequence) objectRef.element).length() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    objectRef.element = "sync_incr";
                }
                if (((CharSequence) objectRef2.element).length() == 0) {
                    z4 = true;
                }
                if (z4) {
                    objectRef2.element = (String) y11.a.h.getValue();
                }
            } else if (Intrinsics.areEqual((String) y11.a.k.getValue(), action)) {
                objectRef.element = "sync_incr";
                objectRef2.element = "sync_type_phone_clone_restore_end";
            } else {
                kg8.K("CloudSyncTriggerReceiver", "[onReceive] invalid parameter! action: ".concat(action), null);
                return;
            }
            StringBuilder a2 = yxh.a("[onReceive] action=", action, " syncMode=");
            a2.append((String) objectRef.element);
            a2.append(", syncFrom=");
            zr2.e(a2, (String) objectRef2.element, "CloudSyncTriggerReceiver", null);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new av3(objectRef, objectRef2, null), 2, null);
        }
    }
}
