package engine.render;

import static org.lwjgl.opengl.GL11C.GL_FLOAT;
import static org.lwjgl.opengl.GL11C.GL_TRIANGLES;
import static org.lwjgl.opengl.GL15C.GL_ARRAY_BUFFER;
import static org.lwjgl.opengl.GL15C.GL_STATIC_DRAW;
import static org.lwjgl.opengl.GL15C.glBindBuffer;
import static org.lwjgl.opengl.GL15C.glBufferData;
import static org.lwjgl.opengl.GL15C.glGenBuffers;
import static org.lwjgl.opengl.GL30C.glBindVertexArray;
import static org.lwjgl.opengl.GL30C.glGenVertexArrays;
import static org.lwjgl.opengl.GL33C.GL_CULL_FACE;
import static org.lwjgl.opengl.GL33C.GL_DEPTH_TEST;
import static org.lwjgl.opengl.GL33C.glDisable;
import static org.lwjgl.opengl.GL33C.glDrawArrays;
import static org.lwjgl.opengl.GL33C.glEnable;
import static org.lwjgl.opengl.GL33C.glEnableVertexAttribArray;
import static org.lwjgl.opengl.GL33C.glVertexAttribPointer;

import engine.render.Camera;
import org.joml.Vector3f;

/** Y축으로만 카메라를 보는 텍스처 쿼드. */
public final class Billboards {

    private final Shader shader;
    private final int vao;

    public Billboards() {
        shader = Shader.load("/shaders/billboard.vert", "/shaders/billboard.frag");
        float[] corners = {
                -0.5f, 0f, 0f, 0f,
                0.5f, 0f, 1f, 0f,
                0.5f, 1f, 1f, 1f,
                -0.5f, 0f, 0f, 0f,
                0.5f, 1f, 1f, 1f,
                -0.5f, 1f, 0f, 1f,
        };
        vao = glGenVertexArrays();
        int vbo = glGenBuffers();
        glBindVertexArray(vao);
        glBindBuffer(GL_ARRAY_BUFFER, vbo);
        glBufferData(GL_ARRAY_BUFFER, corners, GL_STATIC_DRAW);
        int stride = 4 * Float.BYTES;
        glEnableVertexAttribArray(0);
        glVertexAttribPointer(0, 2, GL_FLOAT, false, stride, 0L);
        glEnableVertexAttribArray(1);
        glVertexAttribPointer(1, 2, GL_FLOAT, false, stride, 2L * Float.BYTES);
        glBindVertexArray(0);
    }

    public void draw(Texture texture, float x, float y, float z, float width, float height, Camera camera) {
        glDisable(GL_CULL_FACE);
        glEnable(GL_DEPTH_TEST);
        shader.use();
        shader.setMat4("uView", camera.viewMatrix());
        shader.setMat4("uProjection", camera.projectionMatrix());
        shader.setVec3("uCenter", new Vector3f(x, y, z));
        shader.setVec2("uSize", width, height);
        shader.setVec3("uCameraPos", new Vector3f(camera.x(), camera.y(), camera.z()));
        shader.setInt("uTexture", 0);
        texture.bind();
        glBindVertexArray(vao);
        glDrawArrays(GL_TRIANGLES, 0, 6);
        glBindVertexArray(0);
        glEnable(GL_CULL_FACE);
    }

    public void destroy() {
        shader.destroy();
    }
}
