package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.gallery.foundation.database.provider.GalleryProvider;
import java.io.File;
import java.io.FileDescriptor;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DecodeUtils.java */
/* loaded from: classes10.dex */
public final class w85 {

    /* renamed from: a  reason: collision with root package name */
    public static final Bitmap.Config f11599a = Bitmap.Config.ARGB_8888;

    public static int a(float f) {
        if (Float.compare(f, 0.0f) == 0) {
            return 1;
        }
        int max = Math.max(1, (int) Math.ceil((double) (1.0f / f)));
        if (max <= 8) {
            return tgc.w(max);
        }
        return ((max + 7) / 8) * 8;
    }

    public static int b(int i, int i2, long j) {
        int i3;
        int i4 = (j > -1 ? 1 : (j == -1 ? 0 : -1));
        if (i4 == 0 || j == 0 || i4 == 0) {
            i3 = 1;
        } else {
            i3 = (int) Math.ceil(Math.sqrt((double) (((float) (i * i2)) / ((float) j))));
        }
        if (i3 <= 0) {
            return 1;
        }
        if (i3 <= 8) {
            return tgc.w(i3);
        }
        return ((i3 + 7) / 8) * 8;
    }

    public static int c(float f) {
        int floor;
        if (Float.compare(f, 0.0f) == 0 || (floor = (int) Math.floor((double) (1.0f / f))) <= 1) {
            return 1;
        }
        if (floor > 8) {
            return (floor / 8) * 8;
        }
        if (floor > 0) {
            return Integer.highestOneBit(floor);
        }
        throw new IllegalArgumentException();
    }

    public static Bitmap d(ParcelFileDescriptor parcelFileDescriptor, boolean z) {
        Bitmap decodeByteArray;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                if (parcelFileDescriptor != null) {
                    try {
                        mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
                        byte[] embeddedPicture = mediaMetadataRetriever.getEmbeddedPicture();
                        if (embeddedPicture != null && (decodeByteArray = BitmapFactory.decodeByteArray(embeddedPicture, 0, embeddedPicture.length)) != null) {
                            return decodeByteArray;
                        }
                        if (z) {
                            Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(0);
                            yfa.a(parcelFileDescriptor);
                            try {
                                mediaMetadataRetriever.release();
                            } catch (Exception e) {
                                kg8.o("DecodeUtils", "createVideoThumbnail,release exception", e);
                            }
                            return frameAtTime;
                        }
                        Bitmap frameAtTime2 = mediaMetadataRetriever.getFrameAtTime();
                        yfa.a(parcelFileDescriptor);
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Exception e2) {
                            kg8.o("DecodeUtils", "createVideoThumbnail,release exception", e2);
                        }
                        return frameAtTime2;
                    } catch (Exception e3) {
                        kg8.o("DecodeUtils", "createVideoThumbnail", e3);
                        yfa.a(parcelFileDescriptor);
                        mediaMetadataRetriever.release();
                        return null;
                    }
                } else {
                    yfa.a(parcelFileDescriptor);
                    mediaMetadataRetriever.release();
                    return null;
                }
            } finally {
                yfa.a(parcelFileDescriptor);
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception e4) {
                    kg8.o("DecodeUtils", "createVideoThumbnail,release exception", e4);
                }
            }
        } catch (Exception e5) {
            while (true) {
                kg8.o("DecodeUtils", "createVideoThumbnail,release exception", e5);
                return null;
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 1, insn: 0x0043: MOVE  (r2 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:8:0x0043
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    public static android.graphics.Bitmap e(
/*
[104] Method generation error in method: com.oplus.aiunit.vision.w85.e(long, java.lang.String):android.graphics.Bitmap, file: classes10.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r8v0 ??
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:228)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:195)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:151)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:344)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
    
*/

    public static Bitmap f(File file, ArrayList arrayList) {
        try {
            ksa ksa = new ksa(ImageDecoder.createSource(file));
            LinkedHashMap linkedHashMap = ksa.b;
            if (linkedHashMap.containsKey("allocator")) {
                linkedHashMap.remove("allocator");
            }
            linkedHashMap.put("allocator", new isa());
            Intrinsics.checkNotNullParameter(arrayList, "imagesInfo");
            if (linkedHashMap.containsKey("size")) {
                linkedHashMap.remove("size");
            }
            linkedHashMap.put("size", new ImageDecoder.OnHeaderDecodedListener(arrayList) { // from class: com.oplus.aiunit.vision.jsa

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ List f6022a;
                public final /* synthetic */ int b = 2000;
                public final /* synthetic */ int c = GalleryProvider.VERSION_1500;

                {
                    this.f6022a = r1;
                }

                /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : 0x001f: INVOKE  (r0v5 int A[REMOVE]) = 
                  (wrap: android.util.Size : 0x001b: INVOKE  (r0v4 android.util.Size A[REMOVE]) = (r7v0 android.graphics.ImageDecoder$ImageInfo) type: VIRTUAL call: android.graphics.ImageDecoder.ImageInfo.getSize():android.util.Size)
                 type: VIRTUAL call: android.util.Size.getWidth():int), ('*' char), (wrap: int : 0x002f: INVOKE  (r0v8 int A[REMOVE]) = 
                  (wrap: android.util.Size : 0x002b: INVOKE  (r0v7 android.util.Size A[REMOVE]) = (r7v0 android.graphics.ImageDecoder$ImageInfo) type: VIRTUAL call: android.graphics.ImageDecoder.ImageInfo.getSize():android.util.Size)
                 type: VIRTUAL call: android.util.Size.getHeight():int)] */
                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    List list = this.f6022a;
                    Intrinsics.checkNotNullParameter(list, "$imagesInfo");
                    Intrinsics.checkNotNullParameter(imageDecoder, "decoder");
                    Intrinsics.checkNotNullParameter(imageInfo, "info");
                    Intrinsics.checkNotNullParameter(source, "<anonymous parameter 2>");
                    StringBuilder sb = new StringBuilder();
                    sb.append(imageInfo.getSize().getWidth());
                    sb.append('*');
                    sb.append(imageInfo.getSize().getHeight());
                    list.add(sb.toString());
                    int i = this.b;
                    float f = (float) i;
                    int i2 = this.c;
                    float f2 = (float) i2;
                    if (f / f2 > ((float) imageInfo.getSize().getHeight()) / ((float) imageInfo.getSize().getWidth())) {
                        imageDecoder.setTargetSize(i2, (int) (((float) imageInfo.getSize().getHeight()) * (f2 / ((float) imageInfo.getSize().getWidth()))));
                        return;
                    }
                    imageDecoder.setTargetSize((int) (((float) imageInfo.getSize().getWidth()) * (f / ((float) imageInfo.getSize().getHeight()))), i);
                }
            });
            return ksa.a();
        } catch (Exception e) {
            kg8.o("DecodeUtils", "decode filePath=" + file + " fail=", e);
            return null;
        }
    }

    public static Bitmap g(String str) {
        try {
            return BitmapFactory.decodeFile(str);
        } catch (Exception e) {
            kg8.o("DecodeUtils", "decode filePath=" + str + " fail=", e);
            return null;
        }
    }

    public static BitmapFactory.Options h(FileDescriptor fileDescriptor, BitmapFactory.Options options) {
        if (options == null) {
            options = new BitmapFactory.Options();
        }
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
        options.inJustDecodeBounds = false;
        return options;
    }

    public static BitmapFactory.Options i(InputStream inputStream) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(inputStream, null, options);
        options.inJustDecodeBounds = false;
        return options;
    }

    public static BitmapFactory.Options j(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inJustDecodeBounds = false;
        return options;
    }

    public static void k(Context context, Uri uri, BitmapFactory.Options options) {
        try {
            options.inJustDecodeBounds = true;
            try {
                ParcelFileDescriptor e = ut7.j().e(context, uri);
                if (e != null) {
                    try {
                        BitmapFactory.decodeFileDescriptor(e.getFileDescriptor(), null, options);
                    } catch (Throwable th) {
                        try {
                            e.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (e != null) {
                    e.close();
                }
            } catch (Exception unused) {
                kg8.o("DecodeUtils", "FileAccessManager open file fail e=${e.message}", null);
            }
        } finally {
            options.inJustDecodeBounds = false;
        }
    }

    public static Bitmap l(Bitmap bitmap) {
        Bitmap.Config config;
        if (bitmap == null || bitmap.getConfig() == (config = Bitmap.Config.ARGB_8888)) {
            return bitmap;
        }
        Bitmap copy = bitmap.copy(config, false);
        bitmap.recycle();
        return copy;
    }
}
