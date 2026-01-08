package com.oplus.aiunit.eraser.request;

import android.graphics.Bitmap;
import android.os.Bundle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LivePhotoEliminationRequest {

    /* renamed from: a  reason: collision with root package name */
    public String f1683a;
    public String b;
    public String c;
    public Bitmap d;
    public String e;
    public String f;
    public String g;
    public String h;
    public int i;
    public Bundle j;

    public LivePhotoEliminationRequest(String str, String str2, String str3, Bitmap bitmap, String str4, String str5, int i, String str6, String str7, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str2, "pkg");
        this.f1683a = str;
        this.b = str2;
        this.c = str3;
        this.d = bitmap;
        this.e = str6;
        this.f = str7;
        this.g = str4;
        this.h = str5;
        this.i = i;
    }

    public final String getAppVersion() {
        return this.c;
    }

    public final Bitmap getImage() {
        return this.d;
    }

    public final String getImageResultUri() {
        return this.f;
    }

    public final String getImageUri() {
        return this.e;
    }

    public final Bundle getParams() {
        return this.j;
    }

    public final String getPkg() {
        return this.b;
    }

    public final String getRequestId() {
        return this.f1683a;
    }

    public final int getTimeoutValue() {
        return this.i;
    }

    public final String getVideoBackUri() {
        return this.h;
    }

    public final String getVideoUri() {
        return this.g;
    }

    public final void setAppVersion(String str) {
        this.c = str;
    }

    public final void setImage(Bitmap bitmap) {
        this.d = bitmap;
    }

    public final void setImageResultUri(String str) {
        this.f = str;
    }

    public final void setImageUri(String str) {
        this.e = str;
    }

    public final void setParams(Bundle bundle) {
        this.j = bundle;
    }

    public final void setPkg(String str) {
        this.b = str;
    }

    public final void setRequestId(String str) {
        this.f1683a = str;
    }

    public final void setTimeoutValue(int i) {
        this.i = i;
    }

    public final void setVideoBackUri(String str) {
        this.h = str;
    }

    public final void setVideoUri(String str) {
        this.g = str;
    }

    public /* synthetic */ LivePhotoEliminationRequest(String str, String str2, String str3, Bitmap bitmap, String str4, String str5, int i, String str6, String str7, Bundle bundle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, bitmap, str4, str5, (i2 & 64) != 0 ? -1 : i, (i2 & 128) != 0 ? null : str6, (i2 & 256) != 0 ? null : str7, (i2 & 512) != 0 ? null : bundle);
    }
}
