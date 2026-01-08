package com.coui.appcompat.opensource;

import android.content.res.AssetManager;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.t1c;
import com.oplus.dmp.sdk.BusinessConstants;
import com.support.component.R$layout;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: COUIOpenSourceStatementAdapter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0012\u0013\u0014B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0016J\u0012\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000f¨\u0006\u0015"}, d2 = {"Lcom/coui/appcompat/opensource/COUIOpenSourceStatementAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/coui/appcompat/opensource/StatementSegment;", "Lcom/coui/appcompat/opensource/COUIOpenSourceStatementAdapter$ViewHolder;", "()V", "onBindViewHolder", "", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "loadContent", "", "Landroidx/recyclerview/widget/RecyclerView;", BusinessConstants.AI_RECALL_RESOURCE_FILE, "Companion", "TimeConsumingOperationOnMainThreadException", "ViewHolder", "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCOUIOpenSourceStatementAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COUIOpenSourceStatementAdapter.kt\ncom/coui/appcompat/opensource/COUIOpenSourceStatementAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n1#2:127\n*E\n"})
/* loaded from: classes5.dex */
public final class COUIOpenSourceStatementAdapter extends ListAdapter<StatementSegment, ViewHolder> {
    private static final int CONTENT_CONTAINER_MAX_LINE_COUNT;
    public static final Companion Companion = new Companion(null);

    /* compiled from: COUIOpenSourceStatementAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/coui/appcompat/opensource/COUIOpenSourceStatementAdapter$Companion;", "", "()V", "CONTENT_CONTAINER_MAX_LINE_COUNT", "", "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: COUIOpenSourceStatementAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/coui/appcompat/opensource/COUIOpenSourceStatementAdapter$TimeConsumingOperationOnMainThreadException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "()V", "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class TimeConsumingOperationOnMainThreadException extends RuntimeException {
        public TimeConsumingOperationOnMainThreadException() {
            super("The method loadText is time consuming, can not call this method on main thread");
        }
    }

    /* compiled from: COUIOpenSourceStatementAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/coui/appcompat/opensource/COUIOpenSourceStatementAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "content", "Landroid/widget/TextView;", "getContent", "()Landroid/widget/TextView;", "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView content;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.content = (TextView) view;
        }

        public final TextView getContent() {
            return this.content;
        }
    }

    public COUIOpenSourceStatementAdapter() {
        super(new DiffCallback());
    }

    public static final void loadContent$lambda$4$lambda$3(COUIOpenSourceStatementAdapter cOUIOpenSourceStatementAdapter, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(cOUIOpenSourceStatementAdapter, "this$0");
        Intrinsics.checkNotNullParameter(arrayList, "$statementSegments");
        cOUIOpenSourceStatementAdapter.submitList(arrayList);
    }

    public final String loadContent(RecyclerView recyclerView, String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(str, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        if (!Looper.getMainLooper().isCurrentThread()) {
            ArrayList arrayList = new ArrayList();
            AssetManager assets = recyclerView.getContext().getAssets();
            try {
                Result.Companion companion = Result.Companion;
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(assets.open(str)));
                StringBuilder sb = new StringBuilder();
                boolean z = false;
                int i = 0;
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    i++;
                    if (i % 50 == 0) {
                        sb.append(readLine);
                        String sb2 = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(sb2, "block.toString()");
                        arrayList.add(new StatementSegment(sb2, i));
                        sb = new StringBuilder();
                    } else {
                        sb.append(readLine);
                        Intrinsics.checkNotNullExpressionValue(sb, "append(value)");
                        sb.append('\n');
                        Intrinsics.checkNotNullExpressionValue(sb, "append('\\n')");
                    }
                }
                if (sb.length() > 0) {
                    z = true;
                }
                if (z) {
                    String sb3 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(sb3, "block.toString()");
                    arrayList.add(new StatementSegment(sb3, i + 1));
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReader, null);
                obj = Result.m99constructorimpl(Boolean.valueOf(recyclerView.post(new t1c(1, this, arrayList))));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m107toStringimpl(obj);
        }
        throw new TimeConsumingOperationOnMainThreadException();
    }

    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        viewHolder.getContent().setText(getItem(i).getContent());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = View.inflate(viewGroup.getContext(), R$layout.coui_component_opensource_statement_article_body, null);
        inflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        Intrinsics.checkNotNullExpressionValue(inflate, "textView");
        return new ViewHolder(inflate);
    }
}
