inherit xcp-ng-rpm

SRCREV = "7ab2bb15a1bfe0a9545e443483bb34b99105df8a"

DEPENDS += "xen kernel"

RDEPENDS = "xen"

EXTRA_UPSTREAM_DEPENDS = " \
${ALMA_EPEL_MIRROR}/10.1/x86_64_v2/Packages/lcov-2.0-5.el10_1.alma_altarch.noarch.rpm \
"
