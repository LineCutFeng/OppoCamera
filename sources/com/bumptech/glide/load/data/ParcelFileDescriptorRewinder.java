package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.data.a;
import java.io.IOException;

/* loaded from: classes5.dex */
public final class ParcelFileDescriptorRewinder implements a<ParcelFileDescriptor> {

    /* renamed from: a  reason: collision with root package name */
    public final InternalRewinder f1252a;

    @RequiresApi(21)
    /* loaded from: classes5.dex */
    public static final class InternalRewinder {

        /* renamed from: a  reason: collision with root package name */
        public final ParcelFileDescriptor f1253a;

        public InternalRewinder(ParcelFileDescriptor parcelFileDescriptor) {
            this.f1253a = parcelFileDescriptor;
        }

        public ParcelFileDescriptor rewind() {
            ParcelFileDescriptor parcelFileDescriptor = this.f1253a;
            try {
                Os.lseek(parcelFileDescriptor.getFileDescriptor(), 0, OsConstants.SEEK_SET);
                return parcelFileDescriptor;
            } catch (ErrnoException e) {
                throw new IOException(e);
            }
        }
    }

    @RequiresApi(21)
    /* loaded from: classes5.dex */
    public static final class a implements a.AbstractC0057a<ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.data.a.AbstractC0057a
        @NonNull
        public final Class<ParcelFileDescriptor> a() {
            return ParcelFileDescriptor.class;
        }

        /* Return type fixed from 'com.bumptech.glide.load.data.a' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.bumptech.glide.load.data.a.AbstractC0057a
        @NonNull
        public final a<ParcelFileDescriptor> b(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }
    }

    @RequiresApi(21)
    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.f1252a = new InternalRewinder(parcelFileDescriptor);
    }

    @NonNull
    @RequiresApi(21)
    /* renamed from: a */
    public final ParcelFileDescriptor c() {
        return this.f1252a.rewind();
    }

    @Override // com.bumptech.glide.load.data.a
    public final void b() {
    }
}
