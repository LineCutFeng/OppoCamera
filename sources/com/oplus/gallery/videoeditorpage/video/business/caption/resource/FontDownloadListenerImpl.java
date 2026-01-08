package com.oplus.gallery.videoeditorpage.video.business.caption.resource;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.oae;
import com.oplus.aiunit.vision.tfj;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: FontDownloadListenerImpl.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bd\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012K\u0010\u0017\u001aG\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00060\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u001a\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011RY\u0010\u0017\u001aG\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00060\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/resource/FontDownloadListenerImpl;", "Lcom/oplus/aiunit/vision/oae;", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionFontItem;", "", "progress", MapController.ITEM_LAYER_TAG, "", "onProgress", "onFinish", "Lcom/oplus/gallery/videoeditorpage/resource/util/ErrorCode;", "errCode", "onError", "onCancel", "Landroidx/lifecycle/LifecycleCoroutineScope;", "captionScope", "Landroidx/lifecycle/LifecycleCoroutineScope;", "position", "I", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "", "finished", "notifyItemChangedCallback", "Lkotlin/jvm/functions/Function3;", "<init>", "(Landroidx/lifecycle/LifecycleCoroutineScope;ILkotlin/jvm/functions/Function3;)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class FontDownloadListenerImpl implements oae<CaptionFontItem> {
    private final LifecycleCoroutineScope captionScope;
    private final Function3<CaptionFontItem, Integer, Boolean, Unit> notifyItemChangedCallback;
    private final int position;

    /* compiled from: FontDownloadListenerImpl.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ErrorCode.values().length];
            try {
                iArr[ErrorCode.NO_NETWORK_WHEN_DOWNLOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ErrorCode.NO_NETWORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function3<? super com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem, ? super java.lang.Integer, ? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public FontDownloadListenerImpl(LifecycleCoroutineScope lifecycleCoroutineScope, int i, Function3<? super CaptionFontItem, ? super Integer, ? super Boolean, Unit> function3) {
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "captionScope");
        Intrinsics.checkNotNullParameter(function3, "notifyItemChangedCallback");
        this.captionScope = lifecycleCoroutineScope;
        this.position = i;
        this.notifyItemChangedCallback = function3;
    }

    public void onCancel(CaptionFontItem captionFontItem) {
        Intrinsics.checkNotNullParameter(captionFontItem, MapController.ITEM_LAYER_TAG);
    }

    public void onError(ErrorCode errorCode, CaptionFontItem captionFontItem) {
        int i;
        Intrinsics.checkNotNullParameter(errorCode, "errCode");
        if (nt.c()) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[errorCode.ordinal()];
            if (i2 == 1) {
                i = R$string.videoeditor_download_network_disconnect;
            } else if (i2 != 2) {
                i = R$string.videoeditor_download_fail;
            } else {
                i = R$string.videoeditor_editor_no_network;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.captionScope, tfj.i(Dispatchers.INSTANCE), null, new FontDownloadListenerImpl$onError$1(i, null), 2, null);
            if (captionFontItem != null) {
                captionFontItem.setProgress(0);
                this.notifyItemChangedCallback.invoke(captionFontItem, Integer.valueOf(this.position), Boolean.FALSE);
            }
        }
    }

    public void onFinish(CaptionFontItem captionFontItem) {
        Intrinsics.checkNotNullParameter(captionFontItem, MapController.ITEM_LAYER_TAG);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.captionScope, Dispatchers.getIO(), null, new FontDownloadListenerImpl$onFinish$1(captionFontItem.getZipLocalPath(), captionFontItem, this, null), 2, null);
    }

    public void onProgress(int i, CaptionFontItem captionFontItem) {
        Intrinsics.checkNotNullParameter(captionFontItem, MapController.ITEM_LAYER_TAG);
        this.notifyItemChangedCallback.invoke(captionFontItem, Integer.valueOf(this.position), Boolean.FALSE);
    }
}
