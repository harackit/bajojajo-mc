package com.harackit.bajojajo.entity.gaminggod;

import com.harackit.bajojajo.bajojajo;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Made with Blockbench 5.2.4
 * Exported for Minecraft version 1.17 or later with Mojang mappings
 * @author Harackit
 */

public class GaminggodModel<T extends GaminggodEntity> extends HierarchicalModel<T>
{
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(bajojajo.MODID, "gaminggod-entity"), "main");
	private final ModelPart ROOT;
	private final ModelPart upper_body;
	private final ModelPart torso;
	private final ModelPart head;
	private final ModelPart cranium;
	private final ModelPart right_arm;
	private final ModelPart left_arm;
	private final ModelPart left_leg;
	private final ModelPart left_foot;
	private final ModelPart right_leg;
	private final ModelPart right_foot;

	public GaminggodModel(ModelPart ROOT) {
		this.ROOT = ROOT.getChild("ROOT");
		this.upper_body = this.ROOT.getChild("upper_body");
		this.torso = this.upper_body.getChild("torso");
		this.head = this.upper_body.getChild("head");
		this.cranium = this.head.getChild("cranium");
		this.right_arm = this.upper_body.getChild("right_arm");
		this.left_arm = this.upper_body.getChild("left_arm");
		this.left_leg = this.ROOT.getChild("left_leg");
		this.left_foot = this.left_leg.getChild("left_foot");
		this.right_leg = this.ROOT.getChild("right_leg");
		this.right_foot = this.right_leg.getChild("right_foot");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition ROOT = partdefinition.addOrReplaceChild("ROOT", CubeListBuilder.create(), PartPose.offset(0.0F, 26.0F, 0.0F));

		PartDefinition upper_body = ROOT.addOrReplaceChild("upper_body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition torso = upper_body.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -10.0F, -1.0F, 10.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -9.0F, 0.0F));

		PartDefinition head = upper_body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(30, 26).addBox(-1.0F, 2.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -22.0F, 0.0F));

		PartDefinition cranium = head.addOrReplaceChild("cranium", CubeListBuilder.create().texOffs(0, 14).addBox(-3.0F, -5.0F, -2.0F, 6.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 2.0F, 1.0F));

		PartDefinition right_arm = upper_body.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(20, 26).addBox(-1.0F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(28, 0).addBox(-1.0F, 1.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(10, 32).addBox(-1.0F, 5.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-7.0F, -17.0F, 1.0F));

		PartDefinition left_arm = upper_body.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 29).addBox(-1.0F, -2.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(28, 6).addBox(0.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(30, 31).addBox(0.0F, 4.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(6.0F, -16.0F, 1.0F));

		PartDefinition left_leg = ROOT.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(10, 23).addBox(-1.0F, -1.0F, -1.0F, 3.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -8.0F, 1.0F));

		PartDefinition left_foot = left_leg.addOrReplaceChild("left_foot", CubeListBuilder.create().texOffs(20, 20).addBox(-1.0F, -2.0F, -3.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(20, 30).addBox(-1.0F, -3.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(30, 29).addBox(-1.0F, -1.0F, -4.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 6.0F, 0.0F));

		PartDefinition right_leg = ROOT.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 23).addBox(-2.0F, 0.0F, -1.0F, 3.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -9.0F, 1.0F));

		PartDefinition right_foot = right_leg.addOrReplaceChild("right_foot", CubeListBuilder.create().texOffs(20, 14).addBox(-4.0F, -2.0F, -2.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(10, 29).addBox(-4.0F, -3.0F, 0.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(28, 12).addBox(-4.0F, -1.0F, -3.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, 7.0F, -1.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(GaminggodEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.applyCraniumRotation(netHeadYaw, headPitch);

		if(entity.isInPowderSnow || entity.isInWater() || entity.isInLiquid() || entity.isUnderWater()) {
			this.animate(entity.SWIM_ANIM_STATE, GaminggodAnims.GAMINGGOD_ANIM_SWIM, ageInTicks, 1.0f);
		}
		else {
			this.animateWalk(GaminggodAnims.GAMINGGOD_ANIM_WALK, limbSwing, limbSwingAmount, 2.5F, 2.5F);
		}
        this.animate(entity.IDLE_ANIM_STATE, GaminggodAnims.GAMINGGOD_ANIM_IDLE, ageInTicks, 1.0f);
		this.animate(entity.ATTACK_ANIM_STATE, GaminggodAnims.GAMINGGOD_ANIM_ATTACK, ageInTicks, 1.0f);
	}

    private void applyCraniumRotation(float headYaw, float headPitch) {
        headYaw = Mth.clamp(headYaw, -30f, 30f);
        headPitch = Mth.clamp(headPitch, -25f, 45);
        this.cranium.yRot = headYaw * ((float)Math.PI / 180f);
        this.cranium.xRot = headPitch * ((float)Math.PI / 180f);
    }

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
		ROOT.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
	}

    @Override
    public ModelPart root() {
        return ROOT;
    }
}