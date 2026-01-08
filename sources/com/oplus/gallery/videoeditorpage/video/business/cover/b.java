package com.oplus.gallery.videoeditorpage.video.business.cover;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.ch6;
import com.oplus.gallery.videoeditorpage.video.business.cover.EditorCoverHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorCoverHelper.kt */
/* loaded from: classes11.dex */
public final class b extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ Function4<Boolean, Bitmap, Long, String, Unit> $callback;
    final /* synthetic */ Context $context;
    final /* synthetic */ ch6 $editorEngine;
    final /* synthetic */ boolean $isThumbnail;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function4<? super java.lang.Boolean, ? super android.graphics.Bitmap, ? super java.lang.Long, ? super java.lang.String, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, ch6 ch6, boolean z, Function4<? super Boolean, ? super Bitmap, ? super Long, ? super String, Unit> function4) {
        super(1);
        this.$context = context;
        this.$editorEngine = ch6;
        this.$isThumbnail = z;
        this.$callback = function4;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke(str);
        return Unit.INSTANCE;
    }

    public final void invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "pathStr");
        EditorCoverHelper editorCoverHelper = EditorCoverHelper.f15729a;
        Context context = this.$context;
        ch6 ch6 = this.$editorEngine;
        EditorCoverHelper.CoverMode coverMode = EditorCoverHelper.CoverMode.GALLERY_COVER;
        boolean z = this.$isThumbnail;
        Function4<Boolean, Bitmap, Long, String, Unit> function4 = this.$callback;
        editorCoverHelper.getClass();
        EditorCoverHelper.d(context, ch6, coverMode, 0, str, z, function4);
    }
}
