package com.accountservice;

import android.content.ContentProviderClient;
import android.os.Bundle;
import com.oplus.aiunit.vision.vdo;
import com.platform.usercenter.account.ams.apis.beans.MethodConstant;
import com.platform.usercenter.account.ams.provider.AcAccountSdkInitProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AcRequestHelper.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/content/ContentProviderClient;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class i0 extends Lambda implements Function1<ContentProviderClient, Unit> {
    public final /* synthetic */ String $content;
    public final /* synthetic */ String $fileName;
    public final /* synthetic */ String $key;
    public final /* synthetic */ Ref.ObjectRef<String> $msg;
    public final /* synthetic */ boolean $mustEncrypted;
    public final /* synthetic */ Ref.BooleanRef $res;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i0(Ref.BooleanRef booleanRef, String str, Ref.ObjectRef<String> objectRef, String str2, String str3, boolean z) {
        super(1);
        this.$res = booleanRef;
        this.$fileName = str;
        this.$msg = objectRef;
        this.$key = str2;
        this.$content = str3;
        this.$mustEncrypted = z;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ContentProviderClient contentProviderClient) {
        invoke(contentProviderClient);
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(ContentProviderClient contentProviderClient) {
        T t;
        Bundle call;
        Bundle bundle = new Bundle();
        String str = this.$key;
        String str2 = this.$content;
        boolean z = this.$mustEncrypted;
        bundle.putString(AcAccountSdkInitProvider.EXTRA_SP_KEY, str);
        bundle.putString(AcAccountSdkInitProvider.EXTRA_SP_VALUE, str2);
        bundle.putBoolean(AcAccountSdkInitProvider.EXTRA_SP_MUST_ENCRYPTED, z);
        this.$res.element = (contentProviderClient == null || (call = contentProviderClient.call(MethodConstant.SAVE, this.$fileName, bundle)) == null) ? false : call.getBoolean(AcAccountSdkInitProvider.EXTRA_RESULT);
        Ref.ObjectRef<String> objectRef = this.$msg;
        if (this.$res.element) {
            t = vdo.a(new StringBuilder("write "), this.$fileName, " success!");
        } else {
            t = vdo.a(new StringBuilder("write "), this.$fileName, " error: Call provider error!");
        }
        objectRef.element = t;
    }
}
