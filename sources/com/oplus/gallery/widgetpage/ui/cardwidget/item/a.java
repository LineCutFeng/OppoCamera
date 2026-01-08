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
public final class a extends Lambda implements Function1<Uri, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $currentFilePath;
    final /* synthetic */ fue $itemPath;
    final /* synthetic */ String $nextFilePath;
    final /* synthetic */ fue $setPath;
    final /* synthetic */ int $targetHeight;
    final /* synthetic */ int $targetWidth;
    final /* synthetic */ WidgetViewModel this$0;

    /* compiled from: WidgetViewModel.kt */
    /* renamed from: com.oplus.gallery.widgetpage.ui.cardwidget.item.a$a  reason: collision with other inner class name */
    /* loaded from: classes11.dex */
    public static final class C1050a extends Lambda implements Function1<Uri, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $currentFilePath;
        final /* synthetic */ fue $itemPath;
        final /* synthetic */ String $nextFilePath;
        final /* synthetic */ Uri $previousUri;
        final /* synthetic */ fue $setPath;
        final /* synthetic */ int $targetHeight;
        final /* synthetic */ int $targetWidth;
        final /* synthetic */ WidgetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C1050a(WidgetViewModel widgetViewModel, int i, Uri uri, String str, fue fue, fue fue2, Context context, String str2, int i2) {
            super(1);
            this.this$0 = widgetViewModel;
            this.$targetWidth = i;
            this.$previousUri = uri;
            this.$currentFilePath = str;
            this.$itemPath = fue;
            this.$setPath = fue2;
            this.$context = context;
            this.$nextFilePath = str2;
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
            Intrinsics.checkNotNullParameter(uri, "currentUri");
            WidgetViewModel widgetViewModel = this.this$0;
            int i = this.$targetWidth;
            Uri uri2 = this.$previousUri;
            String str = this.$currentFilePath;
            fue fue = this.$itemPath;
            fue fue2 = this.$setPath;
            Intrinsics.checkNotNullExpressionValue(fue2, "$setPath");
            WidgetViewModel.C(widgetViewModel, i, uri, uri2, str, fue, fue2);
            WidgetViewModel.I(this.this$0, this.$context, this.$nextFilePath, this.$targetWidth, this.$targetHeight, null, 48);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(WidgetViewModel widgetViewModel, Context context, String str, int i, int i2, fue fue, fue fue2, String str2) {
        super(1);
        this.this$0 = widgetViewModel;
        this.$context = context;
        this.$currentFilePath = str;
        this.$targetWidth = i;
        this.$targetHeight = i2;
        this.$itemPath = fue;
        this.$setPath = fue2;
        this.$nextFilePath = str2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Uri uri) {
        invoke(uri);
        return Unit.INSTANCE;
    }

    public final void invoke(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "previousUri");
        WidgetViewModel widgetViewModel = this.this$0;
        Context context = this.$context;
        String str = this.$currentFilePath;
        int i = this.$targetWidth;
        int i2 = this.$targetHeight;
        WidgetViewModel.I(widgetViewModel, context, str, i, i2, new C1050a(widgetViewModel, i, uri, str, this.$itemPath, this.$setPath, context, this.$nextFilePath, i2), 16);
    }
}
