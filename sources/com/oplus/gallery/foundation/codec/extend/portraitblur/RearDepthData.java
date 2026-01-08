package com.oplus.gallery.foundation.codec.extend.portraitblur;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RearDepthStruct.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0017\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b^\u0018\u00002\u00020\u00012\u00020\u0002B½\u0004\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u000100\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0018\u0012\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u000100\u0012\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u000100\u0012\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u000100¢\u0006\u0006\b\u0001\u0010\u0001JÁ\u0004\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001002\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00182\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001002\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001002\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u000100¢\u0006\u0004\b6\u00107J\b\u00109\u001a\u000208H\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010=\u001a\u0004\b>\u0010?R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010=\u001a\u0004\b@\u0010?R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010=\u001a\u0004\bA\u0010?R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010=\u001a\u0004\bB\u0010?R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010=\u001a\u0004\bC\u0010?R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010=\u001a\u0004\bD\u0010?R$\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010=\u001a\u0004\bE\u0010?\"\u0004\bF\u0010GR$\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010=\u001a\u0004\bH\u0010?\"\u0004\bI\u0010GR$\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010=\u001a\u0004\bJ\u0010?\"\u0004\bK\u0010GR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010L\u001a\u0004\b\u0014\u0010M\"\u0004\bN\u0010OR$\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010=\u001a\u0004\bP\u0010?\"\u0004\bQ\u0010GR$\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010=\u001a\u0004\bR\u0010?\"\u0004\bS\u0010GR$\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010=\u001a\u0004\bT\u0010?\"\u0004\bU\u0010GR$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010L\u001a\u0004\b[\u0010M\"\u0004\b\\\u0010OR$\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010=\u001a\u0004\b]\u0010?\"\u0004\b^\u0010GR$\u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010=\u001a\u0004\b_\u0010?\"\u0004\b`\u0010GR$\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010=\u001a\u0004\ba\u0010?\"\u0004\bb\u0010GR$\u0010\u001e\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010=\u001a\u0004\bc\u0010?\"\u0004\bd\u0010GR$\u0010\u001f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010:\u001a\u0004\be\u0010<\"\u0004\bf\u0010gR$\u0010 \u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010=\u001a\u0004\bh\u0010?\"\u0004\bi\u0010GR$\u0010!\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u0010=\u001a\u0004\bj\u0010?\"\u0004\bk\u0010GR$\u0010\"\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010=\u001a\u0004\bl\u0010?\"\u0004\bm\u0010GR$\u0010#\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u0010=\u001a\u0004\bn\u0010?\"\u0004\bo\u0010GR$\u0010$\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010=\u001a\u0004\bp\u0010?\"\u0004\bq\u0010GR$\u0010%\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b%\u0010=\u001a\u0004\br\u0010?\"\u0004\bs\u0010GR$\u0010&\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b&\u0010=\u001a\u0004\b&\u0010?\"\u0004\bt\u0010GR$\u0010'\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010=\u001a\u0004\b'\u0010?\"\u0004\bu\u0010GR$\u0010(\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b(\u0010=\u001a\u0004\b(\u0010?\"\u0004\bv\u0010GR$\u0010)\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010=\u001a\u0004\bw\u0010?\"\u0004\bx\u0010GR$\u0010*\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b*\u0010=\u001a\u0004\by\u0010?\"\u0004\bz\u0010GR$\u0010+\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b+\u0010=\u001a\u0004\b{\u0010?\"\u0004\b|\u0010GR$\u0010,\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010=\u001a\u0004\b}\u0010?\"\u0004\b~\u0010GR%\u0010-\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0013\n\u0004\b-\u0010:\u001a\u0004\b\u0010<\"\u0005\b\u0001\u0010gR&\u0010.\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b.\u0010:\u001a\u0005\b\u0001\u0010<\"\u0005\b\u0001\u0010gR&\u0010/\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b/\u0010=\u001a\u0005\b\u0001\u0010?\"\u0005\b\u0001\u0010GR/\u00101\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001008\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b1\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R&\u00102\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b2\u0010V\u001a\u0005\b\u0001\u0010X\"\u0005\b\u0001\u0010ZR/\u00103\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001008\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b3\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R/\u00104\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001008\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b4\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R/\u00105\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001008\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b5\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\u001f\u0010\u0001\u001a\u0004\u0018\u00010\u00038\u0016X\u0004¢\u0006\u000e\n\u0005\b\u0001\u0010:\u001a\u0005\b\u0001\u0010<¨\u0006\u0001"}, d2 = {"Lcom/oplus/gallery/foundation/codec/extend/portraitblur/RearDepthData;", "Lcom/oplus/gallery/foundation/codec/extend/portraitblur/PortraitBlurDepthData;", "", "", "version", "", "depthWidth", "depthHeight", "focusX", "focusY", "", "blurApertures", "blurValue", "blurStrength", "cameraRoll", "spotlightWidth", "spotlightHeight", "fNumber", "distance", "", "isTeleMaster", "refIndexEv", "minEV", "sceneMode", "", "focusRect", "focusRectValid", "mirrorEnable", "refocusMode", "lightSpotStrength", "triggerLightSpotBright", "curveVal", "shineThres", "shineLevel", "spotSharpenAmount", "spotSharpenRadius", "foregroundBlurScale", "masterType", "isBigfaceEnable", "isPetsEnable", "isMultisemsegEnable", "oplusBokehVersion", "iso", "zoomRatio", "focusRoiType", "shutter", "aecLuxIdx", "faceCount", "", "faces", "faceAngles", "keyPointX", "keyPointY", "keyInter", "copy", "(Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;[F[FLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;[ILjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;[[I[I[[I[[I[[I)Lcom/oplus/gallery/foundation/codec/extend/portraitblur/RearDepthData;", "", "toBytes", "Ljava/lang/Float;", "getVersion", "()Ljava/lang/Float;", "Ljava/lang/Integer;", "getDepthWidth", "()Ljava/lang/Integer;", "getDepthHeight", "getFocusX", "getFocusY", "getBlurStrength", "getCameraRoll", "getSpotlightWidth", "setSpotlightWidth", "(Ljava/lang/Integer;)V", "getSpotlightHeight", "setSpotlightHeight", "getDistance", "setDistance", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setTeleMaster", "(Ljava/lang/Boolean;)V", "getRefIndexEv", "setRefIndexEv", "getMinEV", "setMinEV", "getSceneMode", "setSceneMode", "[I", "getFocusRect", "()[I", "setFocusRect", "([I)V", "getFocusRectValid", "setFocusRectValid", "getMirrorEnable", "setMirrorEnable", "getRefocusMode", "setRefocusMode", "getLightSpotStrength", "setLightSpotStrength", "getTriggerLightSpotBright", "setTriggerLightSpotBright", "getCurveVal", "setCurveVal", "(Ljava/lang/Float;)V", "getShineThres", "setShineThres", "getShineLevel", "setShineLevel", "getSpotSharpenAmount", "setSpotSharpenAmount", "getSpotSharpenRadius", "setSpotSharpenRadius", "getForegroundBlurScale", "setForegroundBlurScale", "getMasterType", "setMasterType", "setBigfaceEnable", "setPetsEnable", "setMultisemsegEnable", "getOplusBokehVersion", "setOplusBokehVersion", "getIso", "setIso", "getZoomRatio", "setZoomRatio", "getFocusRoiType", "setFocusRoiType", "getShutter", "setShutter", "getAecLuxIdx", "setAecLuxIdx", "getFaceCount", "setFaceCount", "[[I", "getFaces", "()[[I", "setFaces", "([[I)V", "getFaceAngles", "setFaceAngles", "getKeyPointX", "setKeyPointX", "getKeyPointY", "setKeyPointY", "getKeyInter", "setKeyInter", "blurStrengthParam", "getBlurStrengthParam", "<init>", "(Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;[F[FLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;[ILjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;[[I[I[[I[[I[[I)V", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nRearDepthStruct.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RearDepthStruct.kt\ncom/oplus/gallery/foundation/codec/extend/portraitblur/RearDepthData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,575:1\n1#2:576\n*E\n"})
/* loaded from: classes9.dex */
public final class RearDepthData extends PortraitBlurDepthData {
    private Float aecLuxIdx;
    private final Integer blurStrength;
    private final Float blurStrengthParam;
    private final Integer cameraRoll;
    private Float curveVal;
    private final Integer depthHeight;
    private final Integer depthWidth;
    private Integer distance;
    private int[] faceAngles;
    private Integer faceCount;
    private int[][] faces;
    private int[] focusRect;
    private Boolean focusRectValid;
    private Integer focusRoiType;
    private final Integer focusX;
    private final Integer focusY;
    private Integer foregroundBlurScale;
    private Integer isBigfaceEnable;
    private Integer isMultisemsegEnable;
    private Integer isPetsEnable;
    private Boolean isTeleMaster;
    private Integer iso;
    private int[][] keyInter;
    private int[][] keyPointX;
    private int[][] keyPointY;
    private Integer lightSpotStrength;
    private Integer masterType;
    private Integer minEV;
    private Integer mirrorEnable;
    private Integer oplusBokehVersion;
    private Integer refIndexEv;
    private Integer refocusMode;
    private Integer sceneMode;
    private Integer shineLevel;
    private Integer shineThres;
    private Float shutter;
    private Integer spotSharpenAmount;
    private Integer spotSharpenRadius;
    private Integer spotlightHeight;
    private Integer spotlightWidth;
    private Integer triggerLightSpotBright;
    private final Float version;
    private Integer zoomRatio;

    public RearDepthData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 8191, null);
    }

    public final RearDepthData copy(Float f, Integer num, Integer num2, Integer num3, Integer num4, float[] fArr, float[] fArr2, Integer num5, Integer num6, Integer num7, Integer num8, Float f2, Integer num9, Boolean bool, Integer num10, Integer num11, Integer num12, int[] iArr, Boolean bool2, Integer num13, Integer num14, Integer num15, Integer num16, Float f3, Integer num17, Integer num18, Integer num19, Integer num20, Integer num21, Integer num22, Integer num23, Integer num24, Integer num25, Integer num26, Integer num27, Integer num28, Integer num29, Float f4, Float f5, Integer num30, int[][] iArr2, int[] iArr3, int[][] iArr4, int[][] iArr5, int[][] iArr6) {
        return new RearDepthData(f, num, num2, num3, num4, fArr, fArr2, num5, num6, num7, num8, f2, num9, bool, num10, num11, num12, iArr, bool2, num13, num14, num15, num16, f3, num17, num18, num19, num20, num21, num22, num23, num24, num25, num26, num27, num28, num29, f4, f5, num30, iArr2, iArr3, iArr4, iArr5, iArr6);
    }

    public final Float getAecLuxIdx() {
        return this.aecLuxIdx;
    }

    public final Integer getBlurStrength() {
        return this.blurStrength;
    }

    @Override // com.oplus.gallery.foundation.codec.extend.portraitblur.PortraitBlurDepthData
    public Float getBlurStrengthParam() {
        return this.blurStrengthParam;
    }

    public final Integer getCameraRoll() {
        return this.cameraRoll;
    }

    public final Float getCurveVal() {
        return this.curveVal;
    }

    public final Integer getDepthHeight() {
        return this.depthHeight;
    }

    public final Integer getDepthWidth() {
        return this.depthWidth;
    }

    public final Integer getDistance() {
        return this.distance;
    }

    public final int[] getFaceAngles() {
        return this.faceAngles;
    }

    public final Integer getFaceCount() {
        return this.faceCount;
    }

    public final int[][] getFaces() {
        return this.faces;
    }

    public final int[] getFocusRect() {
        return this.focusRect;
    }

    public final Boolean getFocusRectValid() {
        return this.focusRectValid;
    }

    public final Integer getFocusRoiType() {
        return this.focusRoiType;
    }

    public final Integer getFocusX() {
        return this.focusX;
    }

    public final Integer getFocusY() {
        return this.focusY;
    }

    public final Integer getForegroundBlurScale() {
        return this.foregroundBlurScale;
    }

    public final Integer getIso() {
        return this.iso;
    }

    public final int[][] getKeyInter() {
        return this.keyInter;
    }

    public final int[][] getKeyPointX() {
        return this.keyPointX;
    }

    public final int[][] getKeyPointY() {
        return this.keyPointY;
    }

    public final Integer getLightSpotStrength() {
        return this.lightSpotStrength;
    }

    public final Integer getMasterType() {
        return this.masterType;
    }

    public final Integer getMinEV() {
        return this.minEV;
    }

    public final Integer getMirrorEnable() {
        return this.mirrorEnable;
    }

    public final Integer getOplusBokehVersion() {
        return this.oplusBokehVersion;
    }

    public final Integer getRefIndexEv() {
        return this.refIndexEv;
    }

    public final Integer getRefocusMode() {
        return this.refocusMode;
    }

    public final Integer getSceneMode() {
        return this.sceneMode;
    }

    public final Integer getShineLevel() {
        return this.shineLevel;
    }

    public final Integer getShineThres() {
        return this.shineThres;
    }

    public final Float getShutter() {
        return this.shutter;
    }

    public final Integer getSpotSharpenAmount() {
        return this.spotSharpenAmount;
    }

    public final Integer getSpotSharpenRadius() {
        return this.spotSharpenRadius;
    }

    public final Integer getSpotlightHeight() {
        return this.spotlightHeight;
    }

    public final Integer getSpotlightWidth() {
        return this.spotlightWidth;
    }

    public final Integer getTriggerLightSpotBright() {
        return this.triggerLightSpotBright;
    }

    public final Float getVersion() {
        return this.version;
    }

    public final Integer getZoomRatio() {
        return this.zoomRatio;
    }

    public final Integer isBigfaceEnable() {
        return this.isBigfaceEnable;
    }

    public final Integer isMultisemsegEnable() {
        return this.isMultisemsegEnable;
    }

    public final Integer isPetsEnable() {
        return this.isPetsEnable;
    }

    public final Boolean isTeleMaster() {
        return this.isTeleMaster;
    }

    public final void setAecLuxIdx(Float f) {
        this.aecLuxIdx = f;
    }

    public final void setBigfaceEnable(Integer num) {
        this.isBigfaceEnable = num;
    }

    public final void setCurveVal(Float f) {
        this.curveVal = f;
    }

    public final void setDistance(Integer num) {
        this.distance = num;
    }

    public final void setFaceAngles(int[] iArr) {
        this.faceAngles = iArr;
    }

    public final void setFaceCount(Integer num) {
        this.faceCount = num;
    }

    public final void setFaces(int[][] iArr) {
        this.faces = iArr;
    }

    public final void setFocusRect(int[] iArr) {
        this.focusRect = iArr;
    }

    public final void setFocusRectValid(Boolean bool) {
        this.focusRectValid = bool;
    }

    public final void setFocusRoiType(Integer num) {
        this.focusRoiType = num;
    }

    public final void setForegroundBlurScale(Integer num) {
        this.foregroundBlurScale = num;
    }

    public final void setIso(Integer num) {
        this.iso = num;
    }

    public final void setKeyInter(int[][] iArr) {
        this.keyInter = iArr;
    }

    public final void setKeyPointX(int[][] iArr) {
        this.keyPointX = iArr;
    }

    public final void setKeyPointY(int[][] iArr) {
        this.keyPointY = iArr;
    }

    public final void setLightSpotStrength(Integer num) {
        this.lightSpotStrength = num;
    }

    public final void setMasterType(Integer num) {
        this.masterType = num;
    }

    public final void setMinEV(Integer num) {
        this.minEV = num;
    }

    public final void setMirrorEnable(Integer num) {
        this.mirrorEnable = num;
    }

    public final void setMultisemsegEnable(Integer num) {
        this.isMultisemsegEnable = num;
    }

    public final void setOplusBokehVersion(Integer num) {
        this.oplusBokehVersion = num;
    }

    public final void setPetsEnable(Integer num) {
        this.isPetsEnable = num;
    }

    public final void setRefIndexEv(Integer num) {
        this.refIndexEv = num;
    }

    public final void setRefocusMode(Integer num) {
        this.refocusMode = num;
    }

    public final void setSceneMode(Integer num) {
        this.sceneMode = num;
    }

    public final void setShineLevel(Integer num) {
        this.shineLevel = num;
    }

    public final void setShineThres(Integer num) {
        this.shineThres = num;
    }

    public final void setShutter(Float f) {
        this.shutter = f;
    }

    public final void setSpotSharpenAmount(Integer num) {
        this.spotSharpenAmount = num;
    }

    public final void setSpotSharpenRadius(Integer num) {
        this.spotSharpenRadius = num;
    }

    public final void setSpotlightHeight(Integer num) {
        this.spotlightHeight = num;
    }

    public final void setSpotlightWidth(Integer num) {
        this.spotlightWidth = num;
    }

    public final void setTeleMaster(Boolean bool) {
        this.isTeleMaster = bool;
    }

    public final void setTriggerLightSpotBright(Integer num) {
        this.triggerLightSpotBright = num;
    }

    public final void setZoomRatio(Integer num) {
        this.zoomRatio = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARNING: Unknown variable types count: 5 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] toBytes() {
        /*
        // Method dump skipped, instructions count: 674
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.codec.extend.portraitblur.RearDepthData.toBytes():byte[]");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ RearDepthData(java.lang.Float r41, java.lang.Integer r42, java.lang.Integer r43, java.lang.Integer r44, java.lang.Integer r45, float[] r46, float[] r47, java.lang.Integer r48, java.lang.Integer r49, java.lang.Integer r50, java.lang.Integer r51, java.lang.Float r52, java.lang.Integer r53, java.lang.Boolean r54, java.lang.Integer r55, java.lang.Integer r56, java.lang.Integer r57, int[] r58, java.lang.Boolean r59, java.lang.Integer r60, java.lang.Integer r61, java.lang.Integer r62, java.lang.Integer r63, java.lang.Float r64, java.lang.Integer r65, java.lang.Integer r66, java.lang.Integer r67, java.lang.Integer r68, java.lang.Integer r69, java.lang.Integer r70, java.lang.Integer r71, java.lang.Integer r72, java.lang.Integer r73, java.lang.Integer r74, java.lang.Integer r75, java.lang.Integer r76, java.lang.Integer r77, java.lang.Float r78, java.lang.Float r79, java.lang.Integer r80, int[][] r81, int[] r82, int[][] r83, int[][] r84, int[][] r85, int r86, int r87, kotlin.jvm.internal.DefaultConstructorMarker r88) {
        /*
        // Method dump skipped, instructions count: 604
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.codec.extend.portraitblur.RearDepthData.<init>(java.lang.Float, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, float[], float[], java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Float, java.lang.Integer, java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, int[], java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Float, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Float, java.lang.Float, java.lang.Integer, int[][], int[], int[][], int[][], int[][], int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public RearDepthData(Float f, Integer num, Integer num2, Integer num3, Integer num4, float[] fArr, float[] fArr2, Integer num5, Integer num6, Integer num7, Integer num8, Float f2, Integer num9, Boolean bool, Integer num10, Integer num11, Integer num12, int[] iArr, Boolean bool2, Integer num13, Integer num14, Integer num15, Integer num16, Float f3, Integer num17, Integer num18, Integer num19, Integer num20, Integer num21, Integer num22, Integer num23, Integer num24, Integer num25, Integer num26, Integer num27, Integer num28, Integer num29, Float f4, Float f5, Integer num30, int[][] iArr2, int[] iArr3, int[][] iArr4, int[][] iArr5, int[][] iArr6) {
        super(f2, fArr, fArr2);
        this.version = f;
        this.depthWidth = num;
        this.depthHeight = num2;
        this.focusX = num3;
        this.focusY = num4;
        this.blurStrength = num5;
        this.cameraRoll = num6;
        this.spotlightWidth = num7;
        this.spotlightHeight = num8;
        this.distance = num9;
        this.isTeleMaster = bool;
        this.refIndexEv = num10;
        this.minEV = num11;
        this.sceneMode = num12;
        this.focusRect = iArr;
        this.focusRectValid = bool2;
        this.mirrorEnable = num13;
        this.refocusMode = num14;
        this.lightSpotStrength = num15;
        this.triggerLightSpotBright = num16;
        this.curveVal = f3;
        this.shineThres = num17;
        this.shineLevel = num18;
        this.spotSharpenAmount = num19;
        this.spotSharpenRadius = num20;
        this.foregroundBlurScale = num21;
        this.masterType = num22;
        this.isBigfaceEnable = num23;
        this.isPetsEnable = num24;
        this.isMultisemsegEnable = num25;
        this.oplusBokehVersion = num26;
        this.iso = num27;
        this.zoomRatio = num28;
        this.focusRoiType = num29;
        this.shutter = f4;
        this.aecLuxIdx = f5;
        this.faceCount = num30;
        this.faces = iArr2;
        this.faceAngles = iArr3;
        this.keyPointX = iArr4;
        this.keyPointY = iArr5;
        this.keyInter = iArr6;
        this.blurStrengthParam = num5 != null ? Float.valueOf((float) num5.intValue()) : null;
    }
}
