package com.oplus.aiunit.vision;

import android.content.UriMatcher;

/* compiled from: StdUriExt.kt */
/* loaded from: classes9.dex */
public final class x8l {

    /* renamed from: a  reason: collision with root package name */
    public static final a f12013a = new a();

    /* compiled from: StdUriExt.kt */
    /* loaded from: classes9.dex */
    public static final class a extends UriMatcher {
        public a() {
            super(-1);
            addURI("media", "*/images/media", 1);
            addURI("media", "*/images/media/#", 2);
            addURI("media", "*/images/media/#/thumbnail", 3);
            addURI("media", "*/images/thumbnails", 4);
            addURI("media", "*/images/thumbnails/#", 5);
            addURI("media", "*/video/media", 6);
            addURI("media", "*/video/media/#", 7);
            addURI("media", "*/video/media/#/thumbnail", 8);
            addURI("media", "*/video/thumbnails", 9);
            addURI("media", "*/video/thumbnails/#", 10);
            addURI("media", "*/file", 11);
            addURI("media", "*/file/#", 12);
            addURI("media", "*/downloads", 13);
            addURI("media", "*/downloads/#", 14);
        }
    }
}
