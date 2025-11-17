{
  description = "My first minecraft mod, just for learning.";

  inputs = {
    nixpkgs.url = "github:nixos/nixpkgs?ref=nixos-unstable";
    flake-parts.url = "github:hercules-ci/flake-parts";
  };

  outputs =
    { flake-parts, ... }@inputs:
    flake-parts.lib.mkFlake { inherit inputs; } {
      systems = [ "x86_64-linux" ];

      perSystem =
        { pkgs, lib, ... }:
        {
          devShells = {
            default = pkgs.mkShell {
              packages = with pkgs; [
                nixd
                nixfmt-rfc-style
                gradle
                openjdk21
                kotlin
              ];

              NIX_LD_LIBRARY_PATH = lib.makeLibraryPath (
                with pkgs;
                [
                  stdenv.cc.cc
                  openssl
                ]
              );
              NIX_LD = lib.fileContents "${pkgs.stdenv.cc}/nix-support/dynamic-linker";
              LD_LIBRARY_PATH = lib.makeLibraryPath (with pkgs; [ libglvnd ]);
            };
          };
        };
    };
}
