package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.mapability.R$color;
import com.oplus.gallery.framework.mapability.R$dimen;
import com.oplus.gallery.framework.mapability.R$drawable;
import com.oplus.gallery.framework.mapability.marker.RoundedImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Landmark.kt */
@SourceDebugExtension({"SMAP\nLandmark.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Landmark.kt\ncom/oplus/gallery/framework/mapability/marker/Landmark\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,287:1\n95#2:288\n95#2:289\n95#2:290\n*S KotlinDebug\n*F\n+ 1 Landmark.kt\ncom/oplus/gallery/framework/mapability/marker/Landmark\n*L\n77#1:288\n90#1:289\n242#1:290\n*E\n"})
/* loaded from: classes9.dex */
public final class bkb {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2404a;
    public int b;
    public int c;
    public final Paint d;
    public final int e;

    public bkb(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f2404a = context;
        Paint paint = new Paint();
        paint.setColor(Color.argb(26, 0, 0, 0));
        paint.setMaskFilter(new BlurMaskFilter(10.0f, BlurMaskFilter.Blur.NORMAL));
        this.d = paint;
        Resources resources = context.getResources();
        int i = R$drawable.map_marker_normal_type_bg;
        this.b = resources.getDrawable(i, null).getIntrinsicWidth();
        this.c = context.getResources().getDrawable(i, null).getIntrinsicHeight();
        this.e = context.getResources().getDimensionPixelSize(R$dimen.map_marker_bg_shadow_padding);
    }

    public final Bitmap a(Bitmap bitmap, String str, IMapAbility.MarkerType markerType) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(markerType, "type");
        int i8 = 3;
        if (bitmap == null || bitmap.isRecycled()) {
            kg8.G(3, "Landmark", "drawBitmap, unexpected bitmap state");
            return Bitmap.createBitmap(0, 0, Bitmap.Config.ARGB_8888);
        }
        IMapAbility.MarkerType markerType2 = IMapAbility.MarkerType.NORMAL;
        Context context = this.f2404a;
        if (markerType == markerType2) {
            i6 = R$drawable.map_marker_normal_type_bg;
            i5 = R$dimen.map_marker_hint_photo_width;
            i4 = R$dimen.map_marker_hint_photo_height;
            i3 = R$dimen.map_marker_hint_photo_margin_top;
            i2 = -2;
            i = -2;
        } else {
            i2 = context.getResources().getDimensionPixelSize(R$dimen.map_marker_small_bg_width);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.map_marker_small_bg_height);
            int i9 = R$drawable.map_marker_small_type_bg;
            i = dimensionPixelSize;
            i6 = i9;
            i5 = R$dimen.map_marker_small_hint_photo_width;
            i4 = R$dimen.map_marker_small_hint_photo_height;
            i3 = R$dimen.map_marker_small_hint_photo_margin_top;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(i2, i));
        frameLayout.setBackground(context.getResources().getDrawable(i6, null));
        RoundedImageView roundedImageView = new RoundedImageView(context, null, 6, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(roundedImageView.getContext().getResources().getDimensionPixelSize(i5), roundedImageView.getContext().getResources().getDimensionPixelSize(i4));
        if (markerType == markerType2) {
            layoutParams.gravity = 1;
        } else {
            layoutParams.setMarginStart(roundedImageView.getContext().getResources().getDimensionPixelSize(R$dimen.map_marker_small_hint_photo_margin_start));
        }
        layoutParams.topMargin = roundedImageView.getContext().getResources().getDimensionPixelSize(i3);
        roundedImageView.setLayoutParams(layoutParams);
        roundedImageView.setImageBitmap(bitmap);
        if (markerType == markerType2) {
            roundedImageView.setForeground(roundedImageView.getContext().getResources().getDrawable(R$drawable.map_marker_mask, null));
        } else {
            roundedImageView.setNormalType(false);
        }
        frameLayout.addView(roundedImageView);
        if (markerType == markerType2) {
            TextView textView = new TextView(context);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(textView.getContext().getResources().getDimensionPixelSize(R$dimen.map_marker_number_width), textView.getContext().getResources().getDimensionPixelSize(R$dimen.map_marker_number_height));
            layoutParams2.gravity = 1;
            layoutParams2.topMargin = textView.getContext().getResources().getDimensionPixelSize(R$dimen.map_marker_number_margin_top);
            textView.setLayoutParams(layoutParams2);
            Resources resources = textView.getContext().getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            Configuration configuration = resources.getConfiguration();
            Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
            if (configuration.getLayoutDirection() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i8 = 5;
            }
            textView.setGravity(i8);
            textView.setMaxLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            textView.setText(str);
            textView.setTypeface(c2n.b());
            textView.setTextSize(0, textView.getContext().getResources().getDimension(R$dimen.map_marker_number_text_size));
            textView.setTextColor(textView.getContext().getResources().getColor(R$color.map_marker_photo_count_text, null));
            frameLayout.addView(textView);
        }
        frameLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        frameLayout.layout(0, 0, frameLayout.getMeasuredWidth(), frameLayout.getMeasuredHeight());
        this.b = frameLayout.getMeasuredWidth();
        this.c = frameLayout.getMeasuredHeight();
        Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getMeasuredWidth(), frameLayout.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        frameLayout.draw(new Canvas(createBitmap));
        int i10 = this.e;
        int i11 = i10 * 2;
        IMapAbility.MarkerType markerType3 = IMapAbility.MarkerType.SMALL;
        Paint paint = this.d;
        if (markerType == markerType3) {
            paint.setColor(Color.argb(64, 0, 0, 0));
            paint.setMaskFilter(new BlurMaskFilter(30.0f, BlurMaskFilter.Blur.NORMAL));
            i7 = i11;
        } else {
            i7 = i10;
        }
        int width = createBitmap.getWidth() + i11;
        int height = createBitmap.getHeight() + i7;
        Bitmap createBitmap2 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap2);
        Bitmap extractAlpha = createBitmap.extractAlpha();
        Intrinsics.checkNotNullExpressionValue(extractAlpha, "extractAlpha(...)");
        if (markerType == markerType3) {
            height -= i10;
        }
        int i12 = width - i10;
        canvas.drawBitmap(extractAlpha, (Rect) null, new Rect(i10, i10, i12, height), paint);
        extractAlpha.recycle();
        canvas.drawBitmap(createBitmap, (Rect) null, new Rect(i10, i10, i12, height), (Paint) null);
        createBitmap.recycle();
        return createBitmap2;
    }
}
