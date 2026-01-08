package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.coui.appcompat.progressbar.COUICircularProgressBar;
import com.oplus.aiunit.vision.ntf;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.section.PhotoCloudSyncSection;
import com.oua.util.IOStreamUtil;
import com.oua.util.OUAFileCipher;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import okhttp3.sse.EventSources;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.input.UncheckedFilterReader;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class ook implements ListenerSet.Event, AsyncLayoutInflater.OnInflateFinishedListener, OUAFileCipher.OuaDataReader, EventSource.Factory, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f8142a;

    public /* synthetic */ ook(Object obj) {
        this.f8142a = obj;
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        return ((UncheckedFilterReader) this.f8142a).lambda$read$2();
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$29((SimpleBasePlayer.State) this.f8142a, (Player.Listener) obj);
    }

    @Override // okhttp3.sse.EventSource.Factory
    public final EventSource newEventSource(Request request, EventSourceListener eventSourceListener) {
        return EventSources.a((OkHttpClient) this.f8142a, request, eventSourceListener);
    }

    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
    public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
        PhotoCloudSyncSection photoCloudSyncSection = (PhotoCloudSyncSection) this.f8142a;
        Intrinsics.checkNotNullParameter(photoCloudSyncSection, "this$0");
        Intrinsics.checkNotNullParameter(view, "inflatedView");
        COUICircularProgressBar cOUICircularProgressBar = (COUICircularProgressBar) view.findViewById(R$id.pb_photo_cloudsync);
        cOUICircularProgressBar.setProgressSize(0);
        photoCloudSyncSection.d = cOUICircularProgressBar;
        photoCloudSyncSection.e = new ntf.c(view, new fcf(photoCloudSyncSection), 24);
        photoCloudSyncSection.e0();
    }

    @Override // com.oua.util.OUAFileCipher.OuaDataReader
    public final byte[] read() {
        return IOStreamUtil.readBytes((InputStream) this.f8142a);
    }
}
