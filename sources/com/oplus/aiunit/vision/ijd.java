package com.oplus.aiunit.vision;

import android.app.Activity;
import android.net.Uri;
import android.nfc.NfcAdapter;
import android.nfc.NfcEvent;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NfcChannelImpl.kt */
/* loaded from: classes9.dex */
public final class ijd implements gea, AutoCloseable {

    /* renamed from: a  reason: collision with root package name */
    public NfcAdapter f5521a;
    public final Method b;
    public final LinkedHashSet c;

    /* compiled from: NfcChannelImpl.kt */
    @SourceDebugExtension({"SMAP\nNfcChannelImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NfcChannelImpl.kt\ncom/oplus/gallery/framework/abilities/sharingability/channel/NfcChannelImpl$registerDataAdapter$createBeamUrisCallBack$1\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,126:1\n37#2,2:127\n*S KotlinDebug\n*F\n+ 1 NfcChannelImpl.kt\ncom/oplus/gallery/framework/abilities/sharingability/channel/NfcChannelImpl$registerDataAdapter$createBeamUrisCallBack$1\n*L\n65#1:127,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<NfcEvent, Uri[]> {
        final /* synthetic */ jjd $dataAdapter;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(jjd jjd) {
            super(1);
            this.$dataAdapter = jjd;
        }

        public final Uri[] invoke(NfcEvent nfcEvent) {
            Intrinsics.checkNotNullParameter(nfcEvent, "<anonymous parameter 0>");
            return (Uri[]) this.$dataAdapter.a().toArray(new Uri[0]);
        }
    }

    public ijd() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(NfcAdapter.class.getMethod("setBeamPushUrisCallback", Uri[].class, Activity.class));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        this.b = (Method) (Result.m105isFailureimpl(obj) ? null : obj);
        this.c = new LinkedHashSet();
    }

    @Override // com.oplus.aiunit.vision.gea
    public final synchronized void a(Activity activity, jjd jjd) {
        Intrinsics.checkNotNullParameter(activity, "key");
        Intrinsics.checkNotNullParameter(jjd, "dataAdapter");
        Intrinsics.checkNotNullParameter(activity, "context");
        Object obj = null;
        if (this.f5521a == null) {
            NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(activity);
            kg8.e("NfcChannelImpl", "[ensureNfcAdapter] new NfcAdapter, " + defaultAdapter, null);
            this.f5521a = defaultAdapter;
        }
        kg8.e("NfcChannelImpl", "[registerDataAdapter], keyActivity : " + activity.getClass().getCanonicalName(), null);
        a aVar = new a(jjd);
        NfcAdapter nfcAdapter = this.f5521a;
        if (nfcAdapter != null) {
            Result.Companion companion = Result.Companion;
            Method method = this.b;
            if (method != null) {
                obj = method.invoke(nfcAdapter, aVar, activity);
            }
            Object r6 = Result.m99constructorimpl(obj);
            Throwable r0 = Result.m102exceptionOrNullimpl(r6);
            if (r0 != null) {
                kg8.o("NfcChannelImpl", "registerDataAdapter: ", r0);
            }
            Result.m98boximpl(r6);
        }
        this.c.add(jjd);
    }

    @Override // com.oplus.aiunit.vision.gea
    public final synchronized void c(Activity activity, jjd jjd) {
        Intrinsics.checkNotNullParameter(activity, "key");
        Intrinsics.checkNotNullParameter(jjd, "dataAdapter");
        Object obj = null;
        kg8.e("NfcChannelImpl", "[unregisterDataAdapter], keyActivity : " + activity.getClass().getCanonicalName(), null);
        Result.Companion companion = Result.Companion;
        NfcAdapter nfcAdapter = this.f5521a;
        if (nfcAdapter != null) {
            Method method = this.b;
            if (method != null) {
                obj = method.invoke(nfcAdapter, null, activity);
            }
            Object r4 = Result.m99constructorimpl(obj);
            Throwable r0 = Result.m102exceptionOrNullimpl(r4);
            if (r0 != null) {
                kg8.o("NfcChannelImpl", "unregisterDataAdapter: ", r0);
            }
            obj = Result.m98boximpl(r4);
        }
        Throwable r42 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(obj));
        if (r42 != null) {
            kg8.o("NfcChannelImpl", "unregisterDataAdapter: ", r42);
        }
        this.c.remove(jjd);
        close();
    }

    @Override // java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.c.isEmpty()) {
            this.f5521a = null;
            kg8.e("NfcChannelImpl", "[close] close NfcChannel success", null);
        }
    }
}
