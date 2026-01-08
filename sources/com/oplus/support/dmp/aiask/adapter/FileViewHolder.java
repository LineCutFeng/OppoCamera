package com.oplus.support.dmp.aiask.adapter;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.oplus.aiunit.vision.r0;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.aiask.data.FileReference;
import com.oplus.dmp.sdk.aiask.data.Reference;
import com.oplus.support.dmp.aiask.R$id;
import com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: ViewHolderFactory.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/support/dmp/aiask/adapter/FileViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "aiaskui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class FileViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public final View f16034a;
    public final AIAskViewModel b;
    public final boolean c;
    public final COUIRoundImageView d;
    public final TextView e;
    public final TextView f;
    public final FrameLayout g;

    /* compiled from: ViewHolderFactory.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f16035a;

        static {
            int[] iArr = new int[FileReference.FileType.values().length];
            try {
                iArr[FileReference.FileType.TYPE_DOC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FileReference.FileType.TYPE_PDF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FileReference.FileType.TYPE_PPT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FileReference.FileType.TYPE_TXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FileReference.FileType.TYPE_EXCEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f16035a = iArr;
        }
    }

    /* compiled from: ViewHolderFactory.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<View, Unit> {
        final /* synthetic */ Reference $item;
        final /* synthetic */ FileViewHolder this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(FileViewHolder fileViewHolder, Reference reference) {
            super(1);
            this.this$0 = fileViewHolder;
            this.$item = reference;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            invoke(view);
            return Unit.INSTANCE;
        }

        public final void invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "it");
            AIAskViewModel aIAskViewModel = this.this$0.b;
            Reference reference = this.$item;
            aIAskViewModel.getClass();
            Intrinsics.checkNotNullParameter(reference, "reference");
            Job unused = BuildersKt__Builders_commonKt.launch$default(aIAskViewModel.h, null, null, new r0(aIAskViewModel, reference, null), 3, null);
            AIAskManager.Companion.getInstance().shareReference(reference);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FileViewHolder(View view, AIAskViewModel aIAskViewModel, boolean z) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(aIAskViewModel, "viewModel");
        this.f16034a = view;
        this.b = aIAskViewModel;
        this.c = z;
        View findViewById = view.findViewById(R$id.ai_ask_item_file_result_logo);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.d = (COUIRoundImageView) findViewById;
        View findViewById2 = view.findViewById(R$id.ai_ask_item_file_result_title);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.e = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R$id.ai_ask_item_file_result_desc);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.f = (TextView) findViewById3;
        View findViewById4 = view.findViewById(R$id.ai_ask_item_file_fl_share_icon);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.g = (FrameLayout) findViewById4;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:74:0x01d4, code lost:
        if (r0 != null) goto L_0x01d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0030, code lost:
        if (r11 != null) goto L_0x0037;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void D(com.oplus.dmp.sdk.aiask.data.Reference r15) {
        /*
        // Method dump skipped, instructions count: 634
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.support.dmp.aiask.adapter.FileViewHolder.D(com.oplus.dmp.sdk.aiask.data.Reference):void");
    }
}
