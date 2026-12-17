package com.mo.twitsave

import com.arthenica.ffmpegkit.FFmpegKit
import com.arthenica.ffmpegkit.ReturnCode
import java.io.File

object StickerConverter {
    private const val MAX_BYTES = 500 * 1024L

    fun toAnimatedWebp(input: File, output: File, seconds: Int = 6): Boolean {
        for (quality in listOf(60, 45, 30, 15)) {
            val cmd = "-y -i ${input.absolutePath} -t $seconds -an " +
                "-vf \"fps=15,scale=512:512:force_original_aspect_ratio=increase,crop=512:512\" " +
                "-loop 0 -vcodec libwebp -lossless 0 -q:v $quality -preset default " +
                output.absolutePath
            val session = FFmpegKit.execute(cmd)
            if (ReturnCode.isSuccess(session.returnCode) && output.length() <= MAX_BYTES) {
                return true
            }
        }
        return output.exists() && output.length() <= MAX_BYTES
    }
}
