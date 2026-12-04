# DFF-Spawner by Mysterdogg

A quick testing tool: type the .dff name of a vehicle or a weapon during normal gameplay and it appears. No menu, no special key.

## Requirements

- GTA San Andreas US 1.0
- CLEO 4.4.4

## Installation

1. Copy `DffSpawner.cs` and `DffSpawner.ini` into the game's `CLEO` folder.

## Settings (DffSpawner.ini)

| Key | Default | What it does |
|---|---|---|
| [General] AZ5 | 1 | Master switch. `Enabled` by default, use `0` to disable it.  |
| [General] ShowStatus | 0 | Short status text when the game starts and when this file is reloaded. `Disabled` by default, use `1` to enable it. |
| [General] ReloadKey | 121 (F10) | Key for relaoding the INI in-game. `F10` *(121)* by default. Uses Windows virtual-key codes, in DECIMAL. Set key to `0` to disable it. |
| [Typing] MinLength | 2 | shortest name that can match (`m4`).  `2` characters by default. |
| [Typing] Delay | 700 | ms of pause before the lookup. `700` ms by default. |
| [Typing] ShowTyping | 0 | show the typed text (to debug names). `Disabled` by default, use `1` to enable it. |
| [Typing] TextTime | 2500 | ms the feedback stays. `2500` ms by default. |
| [Messages] Identifying | 1 | "Identifying model...". `Enabled` by default, use `0` to disable it. |
| [Messages] Found | 1 | "Model found: name". `Enabled` by default, use `0` to disable it. |
| [Messages] NotFound | 1 | "Model not found". `Enabled` by default, use `0` to disable it. |
| [Messages] FoundTime | 500 | ms between "found" and the spawn. `500` ms by default. |
| [Vehicles] Enabled | 1 | vehicles toggle. `Enabled` by default, use `0` to disable it. |
| [Vehicles] Distance | 5.0 | meters in front of the player. `5.0` meters by default. |
| [Vehicles] PutPlayerInside | 1 | driver seat or parked. `Enabled` by default, use `0` to disable it. |
| [Vehicles] DeletePrevious | 1 | delete the last spawned vehicle. `Enabled` by default, use `0` to disable it. |
| [Vehicles] MarkAsNormal | 1 | normal vehicle or script vehicle. `Enabled` by default, use `0` to disable it. |
| [Weapons] Enabled | 1 | weapons toggle. `Enabled` by default, use `0` to disable it. |
| [Weapons] Ammo | 500 | ammo per weapon. `500` ammo by default. |

## Example of usage

| You type | You get |
|---|---|
| `rhino` | a Rhino |
| `swatvan` | a S.W.A.T. van |
| `nrg500` | an NRG-500 |
| `ak47` | an AK-47 |
| `micro_uzi` | a Micro SMG |

## How it works

- The model is requested and loaded before anything else *(up to 120 frames)*.
- The script keeps the last 31 letters, digits and `_` you typed.
- When you stop typing for `Delay` ms *(700 by default)*, it tries the endings of what you typed, longest first, down to `MinLength` characters, and asks the game itself whether that ending is a model name (`CModelInfo::GetModelInfo(name)`, the same lookup the game uses for IDE files). So `xxrhino` still finds `rhino`, and the pause lets `monster` grow into `monstera` before anything is spawned.
- The spot is `Distance` meters in front of the player (+4 m in a vehicle), dropped to the ground *(`get_ground_z_for_3d_coord`)*. Boats go on the water when there is water above the ground there.
- If `PutPlayerInside=1` and you are in a vehicle, you are taken out first.
- `DeletePrevious=1` deletes the last vehicle spawned, unless you are in it.
- The area is cleared *(3 m)* and the vehicle is made with `create_car`, the same command the game's own missions use: it lifts the car by its own height so the wheels sit on the ground.
- `PutPlayerInside=1` puts you in the driver seat *(`warp_char_into_car`)* and puts the camera behind you.
- `MarkAsNormal=1` hands it to the game as a normal vehicle *(`mark_car_as_no_longer_needed`)*, like the traffic the game creates.

## Changelog

- 1.0.0 *(2026-12-04)*: first public version.
