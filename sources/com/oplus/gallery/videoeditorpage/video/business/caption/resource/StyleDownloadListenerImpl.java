package com.oplus.gallery.videoeditorpage.video.business.caption.resource;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.oae;
import com.oplus.aiunit.vision.pv7;
import com.oplus.aiunit.vision.q13;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: StyleDownloadListenerImpl.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bl\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u0012K\u0010\u001a\u001aG\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00040\u0015¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001a\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014RY\u0010\u001a\u001aG\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00040\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001d¨\u0006!"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/resource/StyleDownloadListenerImpl;", "Lcom/oplus/aiunit/vision/oae;", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionStyleItem;", MapController.ITEM_LAYER_TAG, "", "processDownloadedStyle", "processDownloadedFont", "", "progress", "onProgress", "onFinish", "Lcom/oplus/gallery/videoeditorpage/resource/util/ErrorCode;", "errCode", "onError", "onCancel", "Landroidx/lifecycle/LifecycleCoroutineScope;", "captionScope", "Landroidx/lifecycle/LifecycleCoroutineScope;", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionStyleItem;", "position", "I", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "", "finished", "notifyItemChangedCallback", "Lkotlin/jvm/functions/Function3;", "isStyleDownloaded", "Z", "isFontDownloaded", "<init>", "(Landroidx/lifecycle/LifecycleCoroutineScope;Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionStyleItem;ILkotlin/jvm/functions/Function3;)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nStyleDownloadListenerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleDownloadListenerImpl.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/resource/StyleDownloadListenerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n1#2:148\n*E\n"})
/* loaded from: classes11.dex */
public final class StyleDownloadListenerImpl implements oae<CaptionStyleItem> {
    private final LifecycleCoroutineScope captionScope;
    private volatile boolean isFontDownloaded;
    private volatile boolean isStyleDownloaded;
    private final CaptionStyleItem item;
    private final Function3<CaptionStyleItem, Integer, Boolean, Unit> notifyItemChangedCallback;
    private final int position;

    /* compiled from: StyleDownloadListenerImpl.kt */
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

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function3<? super com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem, ? super java.lang.Integer, ? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public StyleDownloadListenerImpl(LifecycleCoroutineScope lifecycleCoroutineScope, CaptionStyleItem captionStyleItem, int i, Function3<? super CaptionStyleItem, ? super Integer, ? super Boolean, Unit> function3) {
        boolean z;
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "captionScope");
        Intrinsics.checkNotNullParameter(captionStyleItem, MapController.ITEM_LAYER_TAG);
        Intrinsics.checkNotNullParameter(function3, "notifyItemChangedCallback");
        this.captionScope = lifecycleCoroutineScope;
        this.item = captionStyleItem;
        this.position = i;
        this.notifyItemChangedCallback = function3;
        if (captionStyleItem.getFontItem() == null) {
            z = true;
        } else {
            z = false;
        }
        this.isFontDownloaded = z;
    }

    /* access modifiers changed from: private */
    public final void processDownloadedFont(CaptionStyleItem captionStyleItem) {
        boolean z;
        CaptionFontItem fontItem = captionStyleItem.getFontItem();
        if (fontItem != null) {
            if (fontItem.getDownloadState() == 1) {
                this.isFontDownloaded = true;
                return;
            }
            String zipLocalPath = fontItem.getZipLocalPath();
            File file = new File(zipLocalPath);
            if (q13.c(file)) {
                if (Intrinsics.areEqual(fontItem.getResourceMd5(), q13.a(file))) {
                    String d = q13.d(zipLocalPath);
                    if (d.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        fontItem.setDownloadState(1);
                        fontItem.setLocalPath(d);
                        this.isFontDownloaded = true;
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void processDownloadedStyle(CaptionStyleItem captionStyleItem) {
        boolean z;
        tt7 tt7;
        if (captionStyleItem.getDownloadState() == 1) {
            this.isStyleDownloaded = true;
            return;
        }
        String zipLocalPath = captionStyleItem.getZipLocalPath();
        File file = new File(zipLocalPath);
        if (q13.c(file)) {
            if (Intrinsics.areEqual(captionStyleItem.getResourceMd5(), q13.a(file))) {
                Intrinsics.checkNotNullParameter(zipLocalPath, "zipFilePath");
                StringBuilder sb = new StringBuilder();
                Context context = zt4.f13129a;
                String str = null;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                sb.append(context.getFilesDir().getAbsolutePath());
                sb.append("/caption/styles/download");
                ArrayList<tt7> A = pv7.A(zipLocalPath, sb.toString());
                if (!(A == null || (tt7 = (tt7) CollectionsKt.firstOrNull((List<? extends Object>) A)) == null)) {
                    str = tt7.f();
                }
                if (str == null) {
                    str = "";
                }
                if (str.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    captionStyleItem.setDownloadState(1);
                    captionStyleItem.setLocalPath(str);
                    this.isStyleDownloaded = true;
                }
            }
        }
    }

    public void onCancel(CaptionStyleItem captionStyleItem) {
        Intrinsics.checkNotNullParameter(captionStyleItem, MapController.ITEM_LAYER_TAG);
    }

    public void onError(ErrorCode errorCode, CaptionStyleItem captionStyleItem) {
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
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.captionScope, tfj.i(Dispatchers.INSTANCE), null, new StyleDownloadListenerImpl$onError$1(i, null), 2, null);
            if (captionStyleItem != null) {
                captionStyleItem.setProgress(0);
                CaptionFontItem fontItem = captionStyleItem.getFontItem();
                if (fontItem != null) {
                    fontItem.setProgress(0);
                }
                this.notifyItemChangedCallback.invoke(captionStyleItem, Integer.valueOf(this.position), Boolean.FALSE);
            }
        }
    }

    public void onFinish(CaptionStyleItem captionStyleItem) {
        Intrinsics.checkNotNullParameter(captionStyleItem, MapController.ITEM_LAYER_TAG);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.captionScope, Dispatchers.getIO(), null, new StyleDownloadListenerImpl$onFinish$1(captionStyleItem, this, null), 2, null);
    }

    public void onProgress(int i, CaptionStyleItem captionStyleItem) {
        Intrinsics.checkNotNullParameter(captionStyleItem, MapController.ITEM_LAYER_TAG);
        this.notifyItemChangedCallback.invoke(captionStyleItem, Integer.valueOf(this.position), Boolean.FALSE);
    }
}
