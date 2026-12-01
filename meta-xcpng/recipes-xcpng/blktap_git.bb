inherit xcp-ng-rpm

SRCREV = "4039b669575cca68782282f1f271da3a692ba31b"
RPM_BRANCH = "v3.55.5-9.0"

DEPENDS += "xen kernel"

RDEPENDS = "xen"

EXTRA_UPSTREAM_DEPENDS = " \
${ALMA_EPEL_MIRROR}/10.1/x86_64_v2/Packages/lcov-2.0-5.el10_1.alma_altarch.noarch.rpm \
"
