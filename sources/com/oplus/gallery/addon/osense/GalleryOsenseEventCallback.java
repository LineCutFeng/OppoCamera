package com.oplus.gallery.addon.osense;

import com.oplus.aiunit.vision.q8j;
import com.oplus.channel.client.utils.Constants;
import com.oplus.osense.eventinfo.OsenseEventCallback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GalleryOsenseEventCallback.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB.\u0012%\b\u0002\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R1\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/addon/osense/GalleryOsenseEventCallback;", "Lcom/oplus/osense/eventinfo/OsenseEventCallback;", "", "reason", "", "onProcessTerminate", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", Constants.METHOD_CALLBACK, "Lkotlin/jvm/functions/Function1;", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class GalleryOsenseEventCallback extends OsenseEventCallback {
    public static final a Companion = new a();
    private static final String TAG = "GalleryOsenseEventCallback";
    private final Function1<String, Unit> callback;

    /* compiled from: GalleryOsenseEventCallback.kt */
    /* loaded from: classes6.dex */
    public static final class a {
    }

    public GalleryOsenseEventCallback() {
        this(null, 1, null);
    }

    public void onProcessTerminate(String str) {
        Intrinsics.checkNotNullParameter(str, "reason");
        q8j.f(TAG, "onProcessTerminate reason: " + str, null);
        Function1<String, Unit> function1 = this.callback;
        if (function1 != null) {
            function1.invoke(str);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public GalleryOsenseEventCallback(Function1<? super String, Unit> function1) {
        this.callback = function1;
    }

    public /* synthetic */ GalleryOsenseEventCallback(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function1);
    }
}
