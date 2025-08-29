SUMMARY = "OpenGL Audio Visualizer using GStreamer"
DESCRIPTION = "A simple audio visualizer that uses GStreamer FFT data and renders with OpenGL"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE.MIT;md5=d41d8cd98f00b204e9800998ecf8427e"


# Replace with your repo or source location
SRC_URI = "git@github.com:ravikumarupadhyay/audioviz.git;protocol=ssh;branch=main"
SRCREV = "030cb33d2af49ccebca74d0588b84a21"

S = "${WORKDIR}/git"

DEPENDS = "gstreamer1.0 gstreamer1.0-plugins-base virtual/libgles2"

inherit cmake pkgconfig

do_install() {
    install -d ${D}${bindir}
    install -m 0755 audioviz ${D}${bindir}/
}

FILES:${PN} += "${bindir}/audioviz"
