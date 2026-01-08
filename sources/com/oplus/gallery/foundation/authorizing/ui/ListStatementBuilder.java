package com.oplus.gallery.foundation.authorizing.ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.dialog.widget.COUIMaxHeightNestedScrollView;
import com.coui.appcompat.statement.COUICheckBoxItemView;
import com.coui.appcompat.statement.COUILinkMovementMethod;
import com.coui.appcompat.statement.PrivacyItem;
import com.oplus.aiunit.vision.aob;
import com.oplus.aiunit.vision.wnb;
import com.oplus.aiunit.vision.ysg;
import com.oplus.gallery.foundation.authorizing.R$id;
import com.oplus.gallery.foundation.authorizing.R$layout;
import com.support.statement.R$dimen;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ListStatementBuilder.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/foundation/authorizing/ui/ListStatementBuilder;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", com.baidu.mapauto.auth.net.a.b, "libauthorizing_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nListStatementBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListStatementBuilder.kt\ncom/oplus/gallery/foundation/authorizing/ui/ListStatementBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,260:1\n1549#2:261\n1620#2,3:262\n1864#2,3:265\n1855#2,2:268\n1855#2,2:270\n*S KotlinDebug\n*F\n+ 1 ListStatementBuilder.kt\ncom/oplus/gallery/foundation/authorizing/ui/ListStatementBuilder\n*L\n163#1:261\n163#1:262,3\n175#1:265,3\n115#1:268,2\n128#1:270,2\n*E\n"})
/* loaded from: classes9.dex */
public class ListStatementBuilder extends COUIAlertDialogBuilder {
    public static final /* synthetic */ int h = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f13956a;
    public View b;
    public LinearLayout c;
    public TextView d;
    public COUIMaxHeightNestedScrollView e;
    public ArrayList<wnb> f = new ArrayList<>();
    public AlertDialog g;

    /* compiled from: ListStatementBuilder.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void a(ArrayList arrayList);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ListStatementBuilder(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13956a = context;
        View inflate = LayoutInflater.from(context).inflate(R$layout.dialog_list_statement_view, (ViewGroup) null);
        this.e = (COUIMaxHeightNestedScrollView) inflate.findViewById(R$id.scroll_view);
        this.c = (LinearLayout) inflate.findViewById(R$id.layout_scroll);
        TextView textView = (TextView) inflate.findViewById(R$id.security_describe_message);
        textView.setMovementMethod(COUILinkMovementMethod.INSTANCE);
        this.d = textView;
        this.b = inflate;
    }

    public final void a(ArrayList arrayList) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(arrayList, "items");
        this.f = arrayList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            wnb wnb = (wnb) it.next();
            arrayList2.add(new PrivacyItem(wnb.f11781a, wnb.b));
        }
        Iterator it2 = arrayList2.iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            COUICheckBoxItemView cOUICheckBoxItemView = new COUICheckBoxItemView(this.f13956a, (PrivacyItem) next);
            cOUICheckBoxItemView.setOnStateChangeListener(new aob(this));
            LinearLayout linearLayout = this.c;
            if (linearLayout != null) {
                linearLayout.addView(cOUICheckBoxItemView, -1, -2);
            }
            if (i3 == arrayList2.size() - 1) {
                cOUICheckBoxItemView.findViewById(com.support.statement.R$id.checkbox_line).setVisibility(8);
            }
            i3 = i4;
        }
        COUIMaxHeightNestedScrollView cOUIMaxHeightNestedScrollView = this.e;
        if (cOUIMaxHeightNestedScrollView != null) {
            if (arrayList2.isEmpty()) {
                i2 = cOUIMaxHeightNestedScrollView.getResources().getDimensionPixelOffset(R$dimen.coui_component_individual_padding_top);
            } else {
                i2 = cOUIMaxHeightNestedScrollView.getResources().getDimensionPixelOffset(R$dimen.coui_component_individual_padding_top_with_checkbox);
            }
            cOUIMaxHeightNestedScrollView.setPadding(cOUIMaxHeightNestedScrollView.getPaddingLeft(), i2, cOUIMaxHeightNestedScrollView.getPaddingRight(), cOUIMaxHeightNestedScrollView.getPaddingBottom());
        }
        TextView textView = this.d;
        if (textView != null) {
            if (arrayList2.isEmpty()) {
                i = textView.getResources().getDimensionPixelOffset(R$dimen.coui_component_individual_padding_bottom);
            } else {
                i = textView.getResources().getDimensionPixelOffset(R$dimen.coui_component_individual_padding_bottom_with_checkbox);
            }
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i);
        }
    }

    public final void b(int i, a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        setPositiveButton(i, (DialogInterface.OnClickListener) new ysg(1, this, aVar));
    }

    public final void c(int i) {
        super.mo84setTitle(i);
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setTitle */
    public final AlertDialog.Builder mo85setTitle(CharSequence charSequence) {
        super.mo85setTitle(charSequence);
        return this;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog show() {
        Activity activity;
        boolean z;
        Context context = this.f13956a;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        setView(this.b);
        setBlurBackgroundDrawable(false);
        AlertDialog show = super.show();
        this.g = show;
        if (show != null) {
            show.getButton(-1).setEnabled(false);
            show.setCanceledOnTouchOutside(false);
        }
        return this.g;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setTitle  reason: collision with other method in class */
    public final COUIAlertDialogBuilder mo85setTitle(CharSequence charSequence) {
        super.mo85setTitle(charSequence);
        return this;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setTitle */
    public final AlertDialog.Builder mo84setTitle(int i) {
        super.mo84setTitle(i);
        return this;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setTitle  reason: collision with other method in class */
    public final COUIAlertDialogBuilder mo84setTitle(int i) {
        super.mo84setTitle(i);
        return this;
    }
}
