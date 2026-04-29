SUMMARY = "Utility to extract, test and view RAR archives"
HOMEPAGE = "https://www.rarlab.com/rar_add.htm"

LICENSE = "unRAR"
LIC_FILES_CHKSUM = "file://license.txt;md5=fc9c335ec05a5f36764ef9ce7a79daa1"
LICENSE_FLAGS = "commercial"

SRC_URI = "https://www.rarlab.com/rar/unrarsrc-${PV}.tar.gz"
SRC_URI[sha256sum] = "3d7b402ce7b9825af32a5f593379269e742c883d9d276527be19d0e9f6a114f9"

S = "${WORKDIR}/unrar"

EXTRA_OEMAKE = "CXX='${CXX}' CPPFLAGS='${CPPFLAGS} ${CXXFLAGS}' LDFLAGS='${LDFLAGS} -pthread' STRIP=true"

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${S}/unrar ${D}${bindir}/unrar
}
