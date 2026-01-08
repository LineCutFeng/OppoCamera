package com.oplus.aiunit.vision;

import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView;
import com.oplus.gallery.framework.abilities.ocloudsync.account.i;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController;
import com.oplus.gallery.videoeditorpage.memories.business.time.TimeSetPickerView;
import com.oplus.tbl.exoplayer2.decoder.OutputBuffer;
import com.oplus.tbl.exoplayer2.text.SimpleSubtitleDecoder;
import com.oplus.tbl.exoplayer2.text.SubtitleOutputBuffer;
import com.platform.usercenter.sdk.verifysystembasic.callback.VerifySysCallBack;
import com.platform.usercenter.sdk.verifysystembasic.data.AcVerifyResultData;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.input.UncheckedFilterInputStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class hok implements ListenerSet.Event, COUISegmentButtonLayout.OnSelectedSegmentChangeListener, VerifySysCallBack, GestureRecognizerView.a, COUINumberPicker.OnValueChangeListener, bkl, OutputBuffer.Owner, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5161a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hok(Object obj, int i) {
        this.f5161a = i;
        this.b = obj;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView.a
    public final void a() {
        EditorStickerUIController editorStickerUIController = (EditorStickerUIController) this.b;
        int i = EditorStickerUIController.a0;
        Intrinsics.checkNotNullParameter(editorStickerUIController, "this$0");
        PhotoEditorView photoEditorView = editorStickerUIController.p.c;
        if (photoEditorView != null) {
            photoEditorView.t();
        }
    }

    @Override // com.platform.usercenter.sdk.verifysystembasic.callback.VerifySysCallBack
    public final void callBack(AcVerifyResultData acVerifyResultData) {
        i.a((Function1) this.b, acVerifyResultData);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        int i = this.f5161a;
        Object obj = this.b;
        switch (i) {
            case 7:
                return ((Exception) obj).toString();
            default:
                return UncheckedFilterInputStream.Builder.b((UncheckedFilterInputStream.Builder) obj);
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$51((SimpleBasePlayer.State) this.b, (Player.Listener) obj);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0021, code lost:
        if (r6 == false) goto L_0x0025;
     */
    @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.OnSelectedSegmentChangeListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onSelectedSegmentChange(int r4, int r5, float r6) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.b
            com.coloros.gallery3d.app.tab.TabFragment r3 = (com.coloros.gallery3d.app.tab.TabFragment) r3
            int r0 = com.coloros.gallery3d.app.tab.TabFragment.f1
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x0015
            r0 = r1
            goto L_0x0016
        L_0x0015:
            r0 = r2
        L_0x0016:
            if (r0 != 0) goto L_0x0024
            r0 = 1065353216(0x3f800000, float:1.0)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 != 0) goto L_0x0020
            r6 = r1
            goto L_0x0021
        L_0x0020:
            r6 = r2
        L_0x0021:
            if (r6 != 0) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            r1 = r2
        L_0x0025:
            r3.R0 = r1
            androidx.viewpager2.widget.ViewPager2 r6 = r3.g0
            if (r6 != 0) goto L_0x0032
            java.lang.String r6 = "viewPager"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r6 = 0
        L_0x0032:
            r6.setCurrentItem(r5)
            r3.X3(r5)
            r3.L3(r4, r5)
            r3.b4(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hok.onSelectedSegmentChange(int, int, float):void");
    }

    @Override // com.coui.appcompat.picker.COUINumberPicker.OnValueChangeListener
    public final void onValueChange(COUINumberPicker cOUINumberPicker, int i, int i2) {
        TimeSetPickerView timeSetPickerView = (TimeSetPickerView) this.b;
        if (i2 != i) {
            int i3 = TimeSetPickerView.k;
            timeSetPickerView.a();
        }
        timeSetPickerView.i = i2;
    }

    @Override // com.oplus.tbl.exoplayer2.decoder.OutputBuffer.Owner
    public final void releaseOutputBuffer(OutputBuffer outputBuffer) {
        ((SimpleSubtitleDecoder) this.b).releaseOutputBuffer((SubtitleOutputBuffer) outputBuffer);
    }
}
