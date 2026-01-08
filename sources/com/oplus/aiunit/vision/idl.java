package com.oplus.aiunit.vision;

import android.content.UriMatcher;
import androidx.annotation.NonNull;
import java.io.InputStream;

/* compiled from: StreamLocalUriFetcher.java */
/* loaded from: classes5.dex */
public final class idl extends kxb<InputStream> {
    public static final UriMatcher d;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        d = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        uriMatcher.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    @Override // com.oplus.aiunit.vision.x35
    @NonNull
    public final Class<InputStream> a() {
        return InputStream.class;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.kxb
    public final void c(InputStream inputStream) {
        inputStream.close();
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0025 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0026  */
    @Override // com.oplus.aiunit.vision.kxb
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(android.content.ContentResolver r3, android.net.Uri r4) {
        /*
            r2 = this;
            android.content.UriMatcher r2 = com.oplus.aiunit.vision.idl.d
            int r2 = r2.match(r4)
            r0 = 1
            if (r2 == r0) goto L_0x0019
            r1 = 3
            if (r2 == r1) goto L_0x0014
            r1 = 5
            if (r2 == r1) goto L_0x0019
            java.io.InputStream r2 = r3.openInputStream(r4)
            goto L_0x0023
        L_0x0014:
            java.io.InputStream r2 = android.provider.ContactsContract.Contacts.openContactPhotoInputStream(r3, r4, r0)
            goto L_0x0023
        L_0x0019:
            android.net.Uri r2 = android.provider.ContactsContract.Contacts.lookupContact(r3, r4)
            if (r2 == 0) goto L_0x0032
            java.io.InputStream r2 = android.provider.ContactsContract.Contacts.openContactPhotoInputStream(r3, r2, r0)
        L_0x0023:
            if (r2 == 0) goto L_0x0026
            return r2
        L_0x0026:
            java.io.FileNotFoundException r2 = new java.io.FileNotFoundException
            java.lang.String r3 = "InputStream is null for "
            java.lang.String r3 = com.oplus.aiunit.vision.zxh.a(r3, r4)
            r2.<init>(r3)
            throw r2
        L_0x0032:
            java.io.FileNotFoundException r2 = new java.io.FileNotFoundException
            java.lang.String r3 = "Contact cannot be found"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.idl.d(android.content.ContentResolver, android.net.Uri):java.lang.Object");
    }
}
