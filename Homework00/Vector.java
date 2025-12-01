/*
 * Written By: Ethan Russell
 */

import java.lang.Math;
import java.util.Arrays;

public class Vector {
  float[] components;

  public Vector(float[] components) {
    this.components = components;
  }

  public int GetDimension() {
    return components.length;
  }

  public float GetComponent(int component) {
    return components[component];
  }

  public float GetMagnitude() {
    float sum = 0.0f;
    for (float component : components) {
      sum += Math.pow(component, 2);
    }
    return (float) Math.sqrt(sum);
  }

  public void AddVector(Vector other) {
    if (components.length != other.GetDimension()) {
      return;
    }
    for (int i = 0; i < components.length; i++) {
      components[i] += other.GetComponent(i);
    }
  }

  public void SubtractVector(Vector other) {
    if (components.length != other.GetDimension()) {
      return;
    }
    for (int i = 0; i < components.length; i++) {
      components[i] -= other.GetComponent(i);
    }
  }

  public String toString() {
    return Arrays.toString(components);
  }
}
