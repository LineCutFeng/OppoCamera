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
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: PhoneLinkFeature.kt */
/* loaded from: classes5.dex */
public final class z5f extends qnb {
    public static final Pattern b = Patterns.PHONE;
    public static final String c = "oppo.intent.action.INSERT_OR_EDIT_IN_MMS";
    public static final String d = "oplus.intent.action.INSERT_OR_EDIT_IN_MMS";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z5f(SuperTextView.b.a aVar) {
        super(aVar);
        Intrinsics.checkNotNullParameter(aVar, "onDeepLinkItemClickListener");
    }

    public static boolean f(String str) {
        if (!TextUtils.isEmpty(str) && str.length() >= 7 && str.length() <= 20) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.qnb
    public final boolean b(String str) {
        Intrinsics.checkNotNullParameter(str, "inputStr");
        if (TextUtils.isEmpty(str) || f(str)) {
            return false;
        }
        return !Pattern.compile("\\D").matcher(str).find();
    }

    @Override // com.oplus.aiunit.vision.qnb
    public final LinkType c() {
        return LinkType.Phone;
    }

    @Override // com.oplus.aiunit.vision.qnb
    public final ArrayList d(Context context, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "inputStr");
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        Matcher matcher = b.matcher(str);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        while (matcher.find()) {
            String group = matcher.group();
            Intrinsics.checkNotNull(group);
            if (!f(group)) {
                if (TextUtils.isEmpty(group)) {
                    str2 = group;
                } else {
                    str2 = new Regex("\\s|\\-|\\.").replace(group, "");
                }
                if (!f(str2)) {
                    int i = StringsKt__StringsKt.indexOf$default((CharSequence) str, group, 0, false, 6, (Object) null);
                    int length = (group.length() + i) - 1;
                    vgl vgl = new vgl();
                    vgl.b = i;
                    vgl.c = length;
                    vgl.f11256a = LinkType.Phone;
                    String substring = str.substring(i, length + 1);
                    Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                    vgl.d = substring;
                    arrayList.add(vgl);
                }
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.qnb
    public final void e(Context context, View view, String str, int i) {
        Boolean bool;
        Boolean bool2;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "inputStr");
        Intrinsics.checkNotNullParameter(view, "archView");
        String replace = new Regex("[^0-9\\+]").replace(str, "");
        COUIPopupListWindow cOUIPopupListWindow = new COUIPopupListWindow(context);
        String[] stringArray = context.getResources().getStringArray(R$array.super_text_number_popupWindow_items);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        try {
            Result.Companion companion = Result.Companion;
            if (new Intent("android.intent.action.DIAL", Uri.fromParts("tel", "", null)).resolveActivity(context.getPackageManager()) != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            c0c.a("SuperLinkManager", "isSupportDial: " + z2);
            bool = Result.m99constructorimpl(Boolean.valueOf(z2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool3 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool3;
        }
        boolean booleanValue = ((Boolean) bool).booleanValue();
        try {
            if (new Intent("android.intent.action.SENDTO", Uri.fromParts("sms", "", null)).resolveActivity(context.getPackageManager()) != null) {
                z = true;
            } else {
                z = false;
            }
            c0c.a("SuperLinkManager", "isSupportSendSms: " + z);
            bool2 = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            bool2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
        }
        Boolean bool4 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool2)) {
            bool2 = bool4;
        }
        boolean booleanValue2 = ((Boolean) bool2).booleanValue();
        boolean a2 = xol.a(context);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        if (booleanValue) {
            hashMap.put(0, "ZERO");
            arrayList.add(new PopupListItem(stringArray[0], true));
        }
        if (booleanValue2) {
            hashMap.put(Integer.valueOf(hashMap.size()), "ONE");
            arrayList.add(new PopupListItem(stringArray[1], true));
        }
        if (a2) {
            hashMap.put(Integer.valueOf(hashMap.size()), "TWO");
            arrayList.add(new PopupListItem(stringArray[2], true));
        }
        hashMap.put(Integer.valueOf(hashMap.size()), "THREE");
        arrayList.add(new PopupListItem(stringArray[3], true));
        cOUIPopupListWindow.setOnItemClickListener(new AdapterView.OnItemClickListener(this, context, replace, hashMap) { // from class: com.oplus.aiunit.vision.x5f
            public final /* synthetic */ z5f b;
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
                z5f z5f = this.b;
                Intrinsics.checkNotNullParameter(z5f, "this$0");
                Context context2 = this.c;
                Intrinsics.checkNotNullParameter(context2, "$context");
                String str2 = this.d;
                Intrinsics.checkNotNullParameter(str2, "$linkString");
                HashMap hashMap2 = this.e;
                Intrinsics.checkNotNullParameter(hashMap2, "$hashMap");
                cOUIPopupListWindow2.dismiss();
                String str3 = (String) hashMap2.get(Integer.valueOf(i2));
                z5f.getClass();
                if (str3 != null) {
                    int hashCode = str3.hashCode();
                    s9e s9e = z5f.f9071a;
                    switch (hashCode) {
                        case 78406:
                            if (str3.equals("ONE")) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SENDTO", Uri.fromParts("sms", str2, null));
                                    intent.putExtra("sms_view_model", false);
                                    context2.startActivity(intent);
                                } catch (ActivityNotFoundException e) {
                                    c0c.b("PhoneLinkFeature", e.toString());
                                }
                                if (xhl.a()) {
                                    Context context3 = gjl.f4611a;
                                    Context context4 = xhl.f12126a;
                                    Intrinsics.checkNotNull(context4);
                                    gjl.d(context4, "phone_number", "send_message");
                                    gjl.e(gjl.c, "e", "f9", true);
                                }
                                s9e.a(PopupItem.SMS_PHONE_NUMBER);
                                return;
                            }
                            return;
                        case 83500:
                            if (str3.equals("TWO")) {
                                Intent intent2 = new Intent(z5f.d);
                                intent2.setType("vnd.android.cursor.item/contact");
                                intent2.putExtra("phone", str2);
                                try {
                                    context2.startActivity(intent2);
                                } catch (ActivityNotFoundException unused) {
                                    Intent intent3 = new Intent(z5f.c);
                                    intent3.setType("vnd.android.cursor.item/contact");
                                    intent3.putExtra("phone", str2);
                                    try {
                                        context2.startActivity(intent3);
                                    } catch (ActivityNotFoundException unused2) {
                                    }
                                }
                                if (xhl.a()) {
                                    Context context5 = gjl.f4611a;
                                    Context context6 = xhl.f12126a;
                                    Intrinsics.checkNotNull(context6);
                                    gjl.d(context6, "phone_number", "save_the_number");
                                    gjl.e(gjl.c, "e", "f10", true);
                                }
                                s9e.a(PopupItem.SAVE_PHONE_NUMBER);
                                return;
                            }
                            return;
                        case 2750120:
                            if (str3.equals("ZERO")) {
                                try {
                                    Intent intent4 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + str2));
                                    intent4.setFlags(268435456);
                                    context2.startActivity(intent4);
                                } catch (Exception e2) {
                                    c0c.b("PhoneLinkFeature", e2.toString());
                                }
                                if (xhl.a()) {
                                    Context context7 = gjl.f4611a;
                                    Context context8 = xhl.f12126a;
                                    Intrinsics.checkNotNull(context8);
                                    gjl.d(context8, "phone_number", "make_a_call");
                                    gjl.e(gjl.c, "e", "f8", true);
                                }
                                s9e.a(PopupItem.CALL_PHONE_NUMBER);
                                return;
                            }
                            return;
                        case 79801726:
                            if (str3.equals("THREE")) {
                                w51.a(context2, str2);
                                if (xhl.a()) {
                                    Context context9 = gjl.f4611a;
                                    Context context10 = xhl.f12126a;
                                    Intrinsics.checkNotNull(context10);
                                    gjl.d(context10, "phone_number", "copy_number");
                                    gjl.e(gjl.c, "e", "f11", true);
                                }
                                s9e.a(PopupItem.COPY_PHONE_NUMBER);
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
            }
        });
        cOUIPopupListWindow.setItemList(arrayList);
        if (xhl.a()) {
            Context context2 = gjl.f4611a;
            Context context3 = xhl.f12126a;
            Intrinsics.checkNotNull(context3);
            gjl.g(context3, "3");
        }
        cOUIPopupListWindow.setDismissTouchOutside(true);
        cOUIPopupListWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.oplus.aiunit.vision.y5f
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                z5f z5f = z5f.this;
                Intrinsics.checkNotNullParameter(z5f, "this$0");
                z5f.getClass();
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
