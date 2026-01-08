package com.oplus.aiunit.vision;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import androidx.core.app.NotificationCompat;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.oplus.supertext.core.data.LinkType;
import com.oplus.supertext.core.view.supertext.SuperTextView;
import com.oplus.supertext.interfaces.PopupItem;
import com.oplus.supertext.ostatic.R$array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: EmailLinkFeature.kt */
/* loaded from: classes5.dex */
public final class b67 extends qnb {
    public static final Pattern b = Patterns.EMAIL_ADDRESS;
    public static final String c = "oppo.intent.action.INSERT_OR_EDIT_IN_MMS";
    public static final String d = "oplus.intent.action.INSERT_OR_EDIT_IN_MMS";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b67(SuperTextView.b.a aVar) {
        super(aVar);
        Intrinsics.checkNotNullParameter(aVar, "onDeepLinkItemClickListener");
    }

    @Override // com.oplus.aiunit.vision.qnb
    public final boolean b(String str) {
        Intrinsics.checkNotNullParameter(str, "inputStr");
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Patterns.EMAIL_ADDRESS.matcher(str).matches();
    }

    @Override // com.oplus.aiunit.vision.qnb
    public final LinkType c() {
        return LinkType.Email;
    }

    @Override // com.oplus.aiunit.vision.qnb
    public final ArrayList d(Context context, String str) {
        Intrinsics.checkNotNullParameter(str, "inputStr");
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        Matcher matcher = b.matcher(str);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        while (matcher.find()) {
            String group = matcher.group();
            Intrinsics.checkNotNull(group);
            int i = StringsKt__StringsKt.indexOf$default((CharSequence) str, group, 0, false, 6, (Object) null);
            int length = (group.length() + i) - 1;
            vgl vgl = new vgl();
            vgl.b = i;
            vgl.c = length;
            vgl.f11256a = LinkType.Email;
            String substring = str.substring(i, length + 1);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            vgl.d = substring;
            arrayList.add(vgl);
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.qnb
    public final void e(Context context, View view, String str, int i) {
        Boolean bool;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "inputStr");
        Intrinsics.checkNotNullParameter(view, "archView");
        COUIPopupListWindow cOUIPopupListWindow = new COUIPopupListWindow(context);
        String[] stringArray = context.getResources().getStringArray(R$array.super_text_eMail_popupWindow_items);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        try {
            Result.Companion companion = Result.Companion;
            if (new Intent("android.intent.action.SENDTO", Uri.fromParts("mailto", "", null)).resolveActivity(context.getPackageManager()) != null) {
                z = true;
            } else {
                z = false;
            }
            c0c.a("SuperLinkManager", "isSupportSendEmail: " + z);
            bool = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        boolean booleanValue = ((Boolean) bool).booleanValue();
        boolean a2 = xol.a(context);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        if (booleanValue) {
            hashMap.put(0, "ZERO");
            arrayList.add(new PopupListItem(stringArray[0], true));
        }
        if (a2) {
            hashMap.put(Integer.valueOf(hashMap.size()), "ONE");
            arrayList.add(new PopupListItem(stringArray[1], true));
        }
        hashMap.put(Integer.valueOf(hashMap.size()), "TWO");
        arrayList.add(new PopupListItem(stringArray[2], true));
        cOUIPopupListWindow.setItemList(arrayList);
        cOUIPopupListWindow.setOnItemClickListener(new AdapterView.OnItemClickListener(this, context, str, hashMap) { // from class: com.oplus.aiunit.vision.z57
            public final /* synthetic */ b67 b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ String d;
            public final /* synthetic */ HashMap e;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view2, int i2, long j) {
                COUIPopupListWindow cOUIPopupListWindow2 = COUIPopupListWindow.this;
                Intrinsics.checkNotNullParameter(cOUIPopupListWindow2, "$popWindow");
                b67 b67 = this.b;
                Intrinsics.checkNotNullParameter(b67, "this$0");
                Context context2 = this.c;
                Intrinsics.checkNotNullParameter(context2, "$context");
                String str2 = this.d;
                Intrinsics.checkNotNullParameter(str2, "$vEmail");
                HashMap hashMap2 = this.e;
                Intrinsics.checkNotNullParameter(hashMap2, "$hashMap");
                cOUIPopupListWindow2.dismiss();
                String str3 = (String) hashMap2.get(Integer.valueOf(i2));
                b67.getClass();
                if (str3 != null) {
                    int hashCode = str3.hashCode();
                    s9e s9e = b67.f9071a;
                    if (hashCode != 78406) {
                        if (hashCode != 83500) {
                            if (hashCode == 2750120 && str3.equals("ZERO")) {
                                try {
                                    context2.startActivity(new Intent("android.intent.action.SENDTO", Uri.fromParts("mailto", str2, null)));
                                } catch (ActivityNotFoundException unused) {
                                    c0c.b("EmailAddressLinkFeature", "ActivityNotFoundException");
                                }
                                if (xhl.a()) {
                                    Context context3 = gjl.f4611a;
                                    Context context4 = xhl.f12126a;
                                    Intrinsics.checkNotNull(context4);
                                    gjl.d(context4, NotificationCompat.CATEGORY_EMAIL, "send_mail");
                                    gjl.e(gjl.c, "e", "f12", true);
                                }
                                s9e.a(PopupItem.SEND_EMAIL);
                            }
                        } else if (str3.equals("TWO")) {
                            w51.a(context2, str2);
                            if (xhl.a()) {
                                Context context5 = gjl.f4611a;
                                Context context6 = xhl.f12126a;
                                Intrinsics.checkNotNull(context6);
                                gjl.d(context6, NotificationCompat.CATEGORY_EMAIL, "copy_the_email_address");
                                gjl.e(gjl.c, "e", "f14", true);
                            }
                            s9e.a(PopupItem.COPY_EMAIL_ADDRESS);
                        }
                    } else if (str3.equals("ONE")) {
                        Intent intent = new Intent(b67.d);
                        intent.setType("vnd.android.cursor.item/contact");
                        intent.putExtra(NotificationCompat.CATEGORY_EMAIL, str2);
                        try {
                            context2.startActivity(intent);
                        } catch (ActivityNotFoundException unused2) {
                            Intent intent2 = new Intent(b67.c);
                            intent2.setType("vnd.android.cursor.item/contact");
                            intent2.putExtra(NotificationCompat.CATEGORY_EMAIL, str2);
                            try {
                                context2.startActivity(intent2);
                            } catch (ActivityNotFoundException unused3) {
                            }
                        }
                        if (xhl.a()) {
                            Context context7 = gjl.f4611a;
                            Context context8 = xhl.f12126a;
                            Intrinsics.checkNotNull(context8);
                            gjl.d(context8, NotificationCompat.CATEGORY_EMAIL, "save_email_addresses");
                            gjl.e(gjl.c, "e", "f13", true);
                        }
                        s9e.a(PopupItem.SAVE_EMAIL_ADDRESS);
                    }
                }
            }
        });
        if (xhl.a()) {
            Context context2 = gjl.f4611a;
            Context context3 = xhl.f12126a;
            Intrinsics.checkNotNull(context3);
            gjl.g(context3, "1");
        }
        cOUIPopupListWindow.setDismissTouchOutside(true);
        cOUIPopupListWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.oplus.aiunit.vision.a67
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                b67 b67 = b67.this;
                Intrinsics.checkNotNullParameter(b67, "this$0");
                b67.getClass();
            }
        });
        if (i != Integer.MAX_VALUE) {
            cOUIPopupListWindow.setWindowLayoutType(i);
        }
        cOUIPopupListWindow.show(view);
    }

    @Override // com.oplus.aiunit.vision.qnb
    public final void a() {
    }
}
