package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.naj;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.support.appcompat.R$color;
import com.support.dialog.R$style;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorNotificationDisplayManager.kt */
@SourceDebugExtension({"SMAP\nEditorNotificationDisplayManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorNotificationDisplayManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/notification/EditorNotificationDisplayManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1#2:124\n*E\n"})
/* loaded from: classes10.dex */
public final class dn6 extends dk8 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dn6(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
    }

    @Override // com.oplus.aiunit.vision.dk8, com.oplus.gallery.foundation.ui.notification.a
    public final void b(Activity activity, NotificationAction notificationAction) {
        COUIButton cOUIButton;
        COUIButton cOUIButton2;
        COUIButton cOUIButton3;
        int i;
        int i2;
        View view;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(notificationAction, "notificationAction");
        if (notificationAction instanceof xf6) {
            xf6 xf6 = (xf6) notificationAction;
            er4.a aVar = new er4.a(R$style.COUIAlertDialog_BottomWarning, activity, Integer.valueOf(com.support.appcompat.R$style.Theme_COUI_Dark_Yellow));
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
            cOUIAlertDialogBuilder.setHasMessageMerge(true);
            Integer num = xf6.h;
            if (num != null) {
                aVar.p(num.intValue(), new DialogInterface.OnClickListener(activity, xf6) { // from class: com.oplus.aiunit.vision.an6

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ xf6 f2000a;
                    public final /* synthetic */ Activity b;

                    {
                        this.f2000a = r2;
                        this.b = r1;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        xf6 xf62 = this.f2000a;
                        Intrinsics.checkNotNullParameter(xf62, "$action");
                        Activity activity2 = this.b;
                        Intrinsics.checkNotNullParameter(activity2, "$activity");
                        xf62.n.d(activity2);
                    }
                });
            }
            Integer num2 = xf6.i;
            if (num2 != null) {
                aVar.n(num2.intValue(), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.bn6
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        xf6 xf62 = xf6.this;
                        Intrinsics.checkNotNullParameter(xf62, "$action");
                        xf62.n.a();
                    }
                });
            }
            Integer num3 = xf6.j;
            if (num3 != null) {
                cOUIAlertDialogBuilder.setNeutralButton(num3.intValue(), (DialogInterface.OnClickListener) new ct3(xf6, 1));
            }
            Integer num4 = xf6.b;
            if (num4 != null) {
                aVar.i(num4.intValue());
            }
            String str = xf6.f;
            if (str != null) {
                aVar.j(str);
            }
            Integer num5 = xf6.c;
            if (num5 != null) {
                aVar.l(num5.intValue());
            }
            String str2 = xf6.g;
            if (str2 != null) {
                aVar.m(str2);
            }
            NotificationAction.a.C0771a a2 = xf6.a();
            Context context = null;
            if (a2 != null) {
                cn6 cn6 = new cn6(activity);
                Intrinsics.checkNotNullParameter(activity, "context");
                Intrinsics.checkNotNullParameter(cn6, "viewInflater");
                Intrinsics.checkNotNullParameter(a2, "viewData");
                if (a2 instanceof naj.a) {
                    view = cn6.invoke((cn6) Integer.valueOf(R$layout.editor_save_dialog_check_box_item));
                    COUICheckBox cOUICheckBox = (COUICheckBox) view.findViewById(R$id.checkbox);
                    view.setOnClickListener(new uj2(cOUICheckBox, 3));
                    cOUICheckBox.setOnStateChangeListener(new db2(a2, cOUICheckBox));
                } else if (a2 instanceof gkd) {
                    view = cn6.invoke((cn6) Integer.valueOf(R$layout.lose_effect_remind_dialog_check_box_item));
                    COUICheckBox cOUICheckBox2 = (COUICheckBox) view.findViewById(R$id.checkbox);
                    view.setOnClickListener(new amk(cOUICheckBox2, 5));
                    cOUICheckBox2.setOnStateChangeListener(new wj8(a2, cOUICheckBox2));
                } else {
                    Intrinsics.checkNotNullParameter(activity, "context");
                    Intrinsics.checkNotNullParameter(cn6, "viewInflater");
                    Intrinsics.checkNotNullParameter(a2, "viewData");
                    view = null;
                }
                if (view != null) {
                    aVar.q(view);
                }
            }
            aVar.e(xf6.d);
            er4 k = aVar.a();
            k.k();
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            int b = vzl.b(context2);
            Button l = k.l(-1);
            if (l instanceof COUIButton) {
                cOUIButton = (COUIButton) l;
            } else {
                cOUIButton = null;
            }
            if (cOUIButton != null) {
                Integer num6 = xf6.k;
                if (num6 != null) {
                    i2 = num6.intValue();
                } else {
                    i2 = b;
                }
                cOUIButton.setTextColor(i2);
            }
            Button l2 = k.l(-3);
            if (l2 instanceof COUIButton) {
                cOUIButton2 = (COUIButton) l2;
            } else {
                cOUIButton2 = null;
            }
            if (cOUIButton2 != null) {
                Integer num7 = xf6.m;
                if (num7 != null) {
                    i = num7.intValue();
                } else {
                    i = b;
                }
                cOUIButton2.setTextColor(i);
            }
            Button l3 = k.l(-2);
            if (l3 instanceof COUIButton) {
                cOUIButton3 = (COUIButton) l3;
            } else {
                cOUIButton3 = null;
            }
            if (cOUIButton3 != null) {
                Integer num8 = xf6.l;
                if (num8 != null) {
                    b = num8.intValue();
                }
                cOUIButton3.setTextColor(b);
            }
            int i3 = R$color.coui_textview_title_text_color;
            View c = k.c(com.support.dialog.R$id.rootView);
            if (c != null) {
                Context context3 = zt4.f13129a;
                if (context3 != null) {
                    context = context3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                c.setBackgroundColor(ContextCompat.getColor(context, i3));
                return;
            }
            return;
        }
        super.b(activity, notificationAction);
    }
}
