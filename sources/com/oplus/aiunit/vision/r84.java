package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Environment;
import android.view.View;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.z84;
import com.oplus.gallery.cobox.systemdependencies.abnormal.CoBoxExportReplyExistsException;
import com.oplus.gallery.cobox.systemdependencies.abnormal.CoBoxExportReplyInternalErrorException;
import com.oplus.gallery.cobox.workflow.ExportMediaType;
import com.oplus.gallery.cobox.workflow.ExportPixelFormat;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.playback.PlaybackThumbLineUIController;
import com.oplus.gallery.pictureeditorpage.app.enhance.OcrResultActivity;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class r84 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9321a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r84(Object obj, int i) {
        this.f9321a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        Object obj;
        lnb lnb;
        Object obj2;
        String str;
        switch (this.f9321a) {
            case 0:
                z84 z84 = (z84) this.b;
                Intrinsics.checkNotNullParameter(z84, "$viewModel");
                z84.getClass();
                kg8.c("CollageExportViewModel", 3, h94.INSTANCE);
                xi7 xi7 = z84.b;
                if (xi7 == null || !xi7.isCancelled()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    z84.a value = z84.c.getValue();
                    if (!(value instanceof z84.a.C0594a) && !(value instanceof z84.a.d)) {
                        z84.e = System.currentTimeMillis();
                        z84.f = false;
                        long j = z84.e;
                        try {
                            Result.Companion companion = Result.Companion;
                            StringBuilder sb = new StringBuilder();
                            if (t0d.j("image/jpeg")) {
                                str = "IMG_";
                            } else if (t0d.n("image/jpeg")) {
                                str = "VID_";
                            } else if (StringsKt.startsWith("image/jpeg", "audio/", true)) {
                                str = "AUD_";
                            } else {
                                throw new IllegalArgumentException("Unsupported mimeType: image/jpeg");
                            }
                            sb.append(str);
                            sb.append(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date(System.currentTimeMillis())));
                            sb.append(".");
                            sb.append(t0d.e("image/jpeg"));
                            String sb2 = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                            tt7 J = a.J(new tt7(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM + tt7.c + "Collage"), sb2), Boolean.valueOf(t0d.j("image/jpeg")));
                            Boolean valueOf = Boolean.valueOf(t0d.j("image/jpeg"));
                            gjd.a aVar = new gjd.a();
                            aVar.f4608a = J;
                            aVar.c = valueOf;
                            bw7 a2 = gnc.a(z84.f12881a.getApplication(), new gjd(aVar));
                            if (a2.f2552a) {
                                kg8.x("CollageExportViewModel", 5, new b94(a2));
                            } else {
                                kg8.s("CollageExportViewModel", 5, null, new c94(a2), 4);
                                a2 = null;
                            }
                            obj = Result.m99constructorimpl(a2);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
                        if (r3 != null) {
                            kg8.s("CollageExportViewModel", 5, null, new d94(r3), 4);
                        }
                        if (Result.m105isFailureimpl(obj)) {
                            obj = null;
                        }
                        bw7 bw7 = (bw7) obj;
                        if (bw7 != null) {
                            z84.d = bw7;
                            z84.c.setValue(z84.a.d.f12885a);
                            k84 H = z84.f12881a.H();
                            H.getClass();
                            H.d = System.currentTimeMillis();
                            H.a();
                            Uri uri = bw7.c;
                            ExportMediaType exportMediaType = ExportMediaType.AUTO;
                            h3b h3b = z84.i;
                            if (rei.a(12)) {
                                lnb = new lnb(bq4.f("collage_support_export_limit_resolution_on_12g_memory", 0));
                            } else if (rei.a(8)) {
                                lnb = new lnb(bq4.f("collage_support_export_limit_resolution_on_8g_memory", 0));
                            } else if (rei.a(4)) {
                                lnb = new lnb(bq4.f("collage_support_export_limit_resolution_on_4g_memory", 0));
                            } else {
                                lnb = new lnb(bq4.f("collage_support_export_limit_resolution_on_other_memory", 0));
                            }
                            ExportPixelFormat exportPixelFormat = ExportPixelFormat.ARGB_8888;
                            a94 a94 = new a94();
                            e94 e94 = new e94();
                            Intrinsics.checkNotNull(uri);
                            qi7 qi7 = new qi7(exportMediaType, uri, h3b, lnb, exportPixelFormat, exportPixelFormat, a94, e94, 2);
                            CollageViewModel collageViewModel = z84.f12881a;
                            collageViewModel.getClass();
                            Intrinsics.checkNotNullParameter(qi7, "options");
                            cx3 cx3 = collageViewModel.D;
                            cx3.getClass();
                            Intrinsics.checkNotNullParameter(qi7, "options");
                            Result result = (Result) cx3.c.M0(new zw3(cx3, qi7));
                            if (result != null) {
                                obj2 = result.m108unboximpl();
                            } else {
                                cj.f("CoBox", ax3.INSTANCE);
                                obj2 = Result.m99constructorimpl(ResultKt.createFailure(new CoBoxExportReplyInternalErrorException("unKnow error, config check exportReply catch exception")));
                            }
                            if (Result.m106isSuccessimpl(obj2)) {
                                xi7 xi72 = (xi7) obj2;
                                z84.b = xi72;
                                xi72.e(new i94(z84));
                                xi72.c(new j94(z84));
                                xi72.f(new k94(z84, j, bw7, xi72));
                            }
                            Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
                            if (r0 != null) {
                                if (r0 instanceof CoBoxExportReplyExistsException) {
                                    kg8.u("CollageExportViewModel", null, new l94(r0), 2);
                                } else if (r0 instanceof CoBoxExportReplyInternalErrorException) {
                                    kg8.u("CollageExportViewModel", null, new m94(r0), 2);
                                } else {
                                    kg8.u("CollageExportViewModel", null, new n94(r0), 2);
                                }
                                k84 H2 = z84.f12881a.H();
                                H2.getClass();
                                H2.e = RangesKt.coerceAtLeast(System.currentTimeMillis() - H2.d, 0L);
                            }
                            z84.f12881a.U();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                PlaybackThumbLineUIController playbackThumbLineUIController = (PlaybackThumbLineUIController) this.b;
                Intrinsics.checkNotNullParameter(playbackThumbLineUIController, "this$0");
                playbackThumbLineUIController.r = true;
                boolean m = playbackThumbLineUIController.m();
                PhotoPlaybackSection.a j2 = playbackThumbLineUIController.j();
                if (m) {
                    j2.pause();
                    return;
                } else {
                    j2.play();
                    return;
                }
            default:
                OcrResultActivity ocrResultActivity = (OcrResultActivity) this.b;
                int i = OcrResultActivity.F;
                ocrResultActivity.getClass();
                kg8.e("OcrResultActivity", "onClick finish()", null);
                ocrResultActivity.finish();
                return;
        }
    }
}
