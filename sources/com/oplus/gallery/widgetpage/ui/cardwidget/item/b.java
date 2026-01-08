package com.oplus.gallery.widgetpage.ui.cardwidget.item;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.fue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WidgetViewModel.kt */
/* loaded from: classes11.dex */
public final class b extends Lambda implements Function1<Uri, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $currentFilePath;
    final /* synthetic */ fue $itemPath;
    final /* synthetic */ String $lastFilePath;
    final /* synthetic */ String $nextFilePath;
    final /* synthetic */ fue $setPath;
    final /* synthetic */ int $targetHeight;
    final /* synthetic */ int $targetWidth;
    final /* synthetic */ WidgetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(WidgetViewModel widgetViewModel, int i, String str, fue fue, fue fue2, String str2, Context context, String str3, int i2) {
        super(1);
        this.this$0 = widgetViewModel;
        this.$targetWidth = i;
        this.$currentFilePath = str;
        this.$itemPath = fue;
        this.$setPath = fue2;
        this.$lastFilePath = str2;
        this.$context = context;
        this.$nextFilePath = str3;
        this.$targetHeight = i2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Uri uri) {
        invoke(uri);
        return Unit.INSTANCE;
    }

    public final void invoke(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        WidgetViewModel widgetViewModel = this.this$0;
        int i = this.$targetWidth;
        String str = this.$currentFilePath;
        fue fue = this.$itemPath;
        fue fue2 = this.$setPath;
        Intrinsics.checkNotNullExpressionValue(fue2, "$setPath");
        WidgetViewModel.C(widgetViewModel, i, uri, null, str, fue, fue2);
        if (this.$lastFilePath == null) {
            WidgetViewModel.I(this.this$0, this.$context, this.$nextFilePath, this.$targetWidth, this.$targetHeight, null, 48);
            Unit unit = Unit.INSTANCE;
        }
    }
}
